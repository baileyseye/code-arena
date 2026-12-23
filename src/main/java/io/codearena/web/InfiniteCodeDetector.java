package io.codearena.web;

import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.BreakTree;
import com.sun.source.tree.ClassTree;
import com.sun.source.tree.CompilationUnitTree;
import com.sun.source.tree.ConditionalExpressionTree;
import com.sun.source.tree.DoWhileLoopTree;
import com.sun.source.tree.EnhancedForLoopTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.ForLoopTree;
import com.sun.source.tree.IfTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.LiteralTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.tree.ReturnTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.SwitchExpressionTree;
import com.sun.source.tree.SwitchTree;
import com.sun.source.tree.ThrowTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.UnaryTree;
import com.sun.source.tree.WhileLoopTree;
import com.sun.source.util.JavacTask;
import com.sun.source.util.TreeScanner;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.ToolProvider;

/**
 * До запуска проверяет пользовательский код на очевидные бесконечные циклы
 * и рекурсию без точки выхода. Сложные случаи дополнительно отсекаются
 * таймаутом изолированного процесса.
 */
final class InfiniteCodeDetector {

    private InfiniteCodeDetector() {
    }

    static List<String> check(String className, String source) {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) {
            return List.of();
        }
        try {
            JavaFileObject file = new SimpleJavaFileObject(
                URI.create("string:///" + className.replace('.', '/') + ".java"),
                JavaFileObject.Kind.SOURCE) {
                @Override
                public CharSequence getCharContent(boolean ignoreEncodingErrors) {
                    return source;
                }
            };
            JavacTask task = (JavacTask) compiler.getTask(null, null, new DiagnosticCollector<>(),
                List.of("-proc:none"), null, List.of(file));
            List<String> problems = new ArrayList<>();
            Detector detector = new Detector(problems);
            for (CompilationUnitTree unit : task.parse()) {
                detector.scan(unit, null);
            }
            return problems;
        } catch (Exception e) {
            return List.of();
        }
    }

    private static final class Detector extends TreeScanner<Void, Void> {

        private final List<String> problems;
        private final Deque<LoopState> loops = new ArrayDeque<>();
        private final Deque<Breakable> breakables = new ArrayDeque<>();

        private Detector(List<String> problems) {
            this.problems = problems;
        }

        @Override
        public Void visitClass(ClassTree node, Void p) {
            Deque<LoopState> savedLoops = new ArrayDeque<>(loops);
            Deque<Breakable> savedBreakables = new ArrayDeque<>(breakables);
            loops.clear();
            breakables.clear();
            try {
                return super.visitClass(node, p);
            } finally {
                loops.clear();
                loops.addAll(savedLoops);
                breakables.clear();
                breakables.addAll(savedBreakables);
            }
        }

        @Override
        public Void visitLambdaExpression(LambdaExpressionTree node, Void p) {
            Deque<LoopState> savedLoops = new ArrayDeque<>(loops);
            Deque<Breakable> savedBreakables = new ArrayDeque<>(breakables);
            loops.clear();
            breakables.clear();
            try {
                return super.visitLambdaExpression(node, p);
            } finally {
                loops.clear();
                loops.addAll(savedLoops);
                breakables.clear();
                breakables.addAll(savedBreakables);
            }
        }

        @Override
        public Void visitMethod(MethodTree node, Void p) {
            if (node.getBody() != null) {
                checkRecursion(node);
            }
            return super.visitMethod(node, p);
        }

        @Override
        public Void visitWhileLoop(WhileLoopTree node, Void p) {
            boolean always = isAlwaysTrue(node.getCondition());
            scan(node.getCondition(), p);
            return scanLoopBody(node.getStatement(), always, "while (true)", p);
        }

        @Override
        public Void visitDoWhileLoop(DoWhileLoopTree node, Void p) {
            boolean always = isAlwaysTrue(node.getCondition());
            Void result = scanLoopBody(node.getStatement(), always, "do ... while (true)", p);
            scan(node.getCondition(), p);
            return result;
        }

        @Override
        public Void visitForLoop(ForLoopTree node, Void p) {
            boolean always = node.getCondition() == null || isAlwaysTrue(node.getCondition());
            for (StatementTree init : node.getInitializer()) {
                scan(init, p);
            }
            if (node.getCondition() != null) {
                scan(node.getCondition(), p);
            }
            for (StatementTree update : node.getUpdate()) {
                scan(update, p);
            }
            return scanLoopBody(node.getStatement(), always, "for (;;)", p);
        }

        @Override
        public Void visitEnhancedForLoop(EnhancedForLoopTree node, Void p) {
            scan(node.getExpression(), p);
            return scanLoopBody(node.getStatement(), false, "", p);
        }

        @Override
        public Void visitSwitch(SwitchTree node, Void p) {
            breakables.push(new Breakable(null));
            try {
                return super.visitSwitch(node, p);
            } finally {
                breakables.pop();
            }
        }

        @Override
        public Void visitReturn(ReturnTree node, Void p) {
            markEnclosingLoopsAsExited();
            return super.visitReturn(node, p);
        }

        @Override
        public Void visitThrow(ThrowTree node, Void p) {
            markEnclosingLoopsAsExited();
            return super.visitThrow(node, p);
        }

        @Override
        public Void visitBreak(BreakTree node, Void p) {
            if (node.getLabel() != null) {
                markEnclosingLoopsAsExited();
            } else if (!breakables.isEmpty()) {
                Breakable target = breakables.peek();
                if (target.loop() != null) {
                    target.loop().hasExit = true;
                }
            }
            return super.visitBreak(node, p);
        }

        private Void scanLoopBody(StatementTree body, boolean alwaysTrue, String label, Void p) {
            LoopState state = new LoopState();
            loops.push(state);
            breakables.push(new Breakable(state));
            try {
                scan(body, p);
            } finally {
                breakables.pop();
                loops.pop();
            }
            if (alwaysTrue && !state.hasExit) {
                problems.add("Бесконечный цикл: " + label
                    + " не содержит выхода (break, return или throw), поэтому выполнение не завершится.");
            }
            return null;
        }

        private void markEnclosingLoopsAsExited() {
            for (LoopState loop : loops) {
                loop.hasExit = true;
            }
        }

        private boolean isAlwaysTrue(ExpressionTree expression) {
            if (expression == null) {
                return true;
            }
            if (expression instanceof ParenthesizedTree parenthesized) {
                return isAlwaysTrue(parenthesized.getExpression());
            }
            if (expression instanceof LiteralTree literal) {
                return Boolean.TRUE.equals(literal.getValue());
            }
            if (expression instanceof UnaryTree unary && unary.getKind() == Tree.Kind.LOGICAL_COMPLEMENT) {
                return isAlwaysFalse(unary.getExpression());
            }
            if (expression instanceof BinaryTree binary) {
                if (binary.getKind() == Tree.Kind.EQUAL_TO || binary.getKind() == Tree.Kind.NOT_EQUAL_TO) {
                    Object left = literalValue(binary.getLeftOperand());
                    Object right = literalValue(binary.getRightOperand());
                    if (left != null && right != null) {
                        boolean equal = left.equals(right);
                        return (binary.getKind() == Tree.Kind.EQUAL_TO) == equal;
                    }
                }
                if (binary.getKind() == Tree.Kind.CONDITIONAL_AND) {
                    return isAlwaysTrue(binary.getLeftOperand()) && isAlwaysTrue(binary.getRightOperand());
                }
                if (binary.getKind() == Tree.Kind.CONDITIONAL_OR) {
                    return isAlwaysTrue(binary.getLeftOperand()) || isAlwaysTrue(binary.getRightOperand());
                }
            }
            return false;
        }

        private boolean isAlwaysFalse(ExpressionTree expression) {
            if (expression instanceof ParenthesizedTree parenthesized) {
                return isAlwaysFalse(parenthesized.getExpression());
            }
            if (expression instanceof LiteralTree literal) {
                return Boolean.FALSE.equals(literal.getValue());
            }
            if (expression instanceof UnaryTree unary && unary.getKind() == Tree.Kind.LOGICAL_COMPLEMENT) {
                return isAlwaysTrue(unary.getExpression());
            }
            return false;
        }

        private Object literalValue(ExpressionTree expression) {
            if (expression instanceof ParenthesizedTree parenthesized) {
                return literalValue(parenthesized.getExpression());
            }
            if (expression instanceof LiteralTree literal) {
                return literal.getValue();
            }
            return null;
        }

        private void checkRecursion(MethodTree method) {
            String name = method.getName().toString();
            if ("<init>".equals(name)) {
                return;
            }
            RecursionScanner scanner = new RecursionScanner(name);
            scanner.scan(method.getBody(), null);
            if (scanner.hasSelfCall && !scanner.hasBranch) {
                problems.add("Рекурсия без точки выхода: метод " + name
                    + " вызывает сам себя без условия выхода.");
            }
        }
    }

    private static final class RecursionScanner extends TreeScanner<Void, Void> {

        private final String methodName;
        private boolean hasSelfCall;
        private boolean hasBranch;

        private RecursionScanner(String methodName) {
            this.methodName = methodName;
        }

        @Override
        public Void visitMethodInvocation(MethodInvocationTree node, Void p) {
            if (node.getMethodSelect() instanceof IdentifierTree identifier
                && identifier.getName().contentEquals(methodName)) {
                hasSelfCall = true;
            }
            if (node.getMethodSelect() instanceof MemberSelectTree select
                && select.getIdentifier().contentEquals(methodName)
                && select.getExpression() instanceof IdentifierTree receiver
                && (receiver.getName().contentEquals("this") || receiver.getName().contentEquals("super"))) {
                hasSelfCall = true;
            }
            return super.visitMethodInvocation(node, p);
        }

        @Override
        public Void visitIf(IfTree node, Void p) {
            hasBranch = true;
            return super.visitIf(node, p);
        }

        @Override
        public Void visitConditionalExpression(ConditionalExpressionTree node, Void p) {
            hasBranch = true;
            return super.visitConditionalExpression(node, p);
        }

        @Override
        public Void visitSwitch(SwitchTree node, Void p) {
            hasBranch = true;
            return super.visitSwitch(node, p);
        }

        @Override
        public Void visitSwitchExpression(SwitchExpressionTree node, Void p) {
            hasBranch = true;
            return super.visitSwitchExpression(node, p);
        }

        @Override
        public Void visitBinary(BinaryTree node, Void p) {
            if (node.getKind() == Tree.Kind.CONDITIONAL_AND || node.getKind() == Tree.Kind.CONDITIONAL_OR) {
                hasBranch = true;
            }
            return super.visitBinary(node, p);
        }

        @Override
        public Void visitClass(ClassTree node, Void p) {
            return null;
        }

        @Override
        public Void visitLambdaExpression(LambdaExpressionTree node, Void p) {
            return null;
        }
    }

    private static final class LoopState {
        private boolean hasExit;
    }

    private record Breakable(LoopState loop) {
    }
}
