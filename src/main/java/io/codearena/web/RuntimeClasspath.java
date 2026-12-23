package io.codearena.web;

import java.io.InputStream;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/**
 * Возвращает classpath для javac. При запуске из executable jar зависимости лежат
 * внутри BOOT-INF/lib и не видны компилятору как отдельные файлы, поэтому один раз
 * распаковывает их во временный каталог.
 */
final class RuntimeClasspath {

    private static volatile String compileClasspath;

    private RuntimeClasspath() {
    }

    static String forCompilation() {
        String cached = compileClasspath;
        if (cached != null) {
            return cached;
        }
        String classpath = System.getProperty("java.class.path", "");
        if (!IsolatedProcess.runsFromExecutableJar(classpath)) {
            compileClasspath = classpath;
            return classpath;
        }
        return extractNestedLibraries(classpath);
    }

    private static synchronized String extractNestedLibraries(String jarPath) {
        if (compileClasspath != null) {
            return compileClasspath;
        }
        Path libDir = Path.of(System.getProperty("java.io.tmpdir"), "code-arena-runtime-libs");
        try {
            Files.createDirectories(libDir);
            Path classesDir = libDir.resolve("classes");
            Files.createDirectories(classesDir);
            List<String> extracted = new ArrayList<>();
            extracted.add(classesDir.toString());
            try (JarFile jar = new JarFile(jarPath)) {
                Enumeration<JarEntry> entries = jar.entries();
                while (entries.hasMoreElements()) {
                    JarEntry entry = entries.nextElement();
                    String name = entry.getName();
                    if (entry.isDirectory()) {
                        continue;
                    }
                    if (name.startsWith("BOOT-INF/classes/")) {
                        Path target = classesDir.resolve(name.substring("BOOT-INF/classes/".length())).normalize();
                        if (!target.startsWith(classesDir)) {
                            continue;
                        }
                        if (target.getParent() != null) {
                            Files.createDirectories(target.getParent());
                        }
                        try (InputStream input = jar.getInputStream(entry)) {
                            Files.copy(input, target, StandardCopyOption.REPLACE_EXISTING);
                        }
                        continue;
                    }
                    if (!name.startsWith("BOOT-INF/lib/") || !name.endsWith(".jar")) {
                        continue;
                    }
                    Path target = libDir.resolve(Path.of(name).getFileName().toString());
                    if (!Files.exists(target) || Files.size(target) != entry.getSize()) {
                        try (InputStream input = jar.getInputStream(entry)) {
                            Files.copy(input, target, StandardCopyOption.REPLACE_EXISTING);
                        }
                    }
                    extracted.add(target.toString());
                }
            }
            compileClasspath = String.join(File.pathSeparator, extracted) + File.pathSeparator + jarPath;
        } catch (Exception e) {
            compileClasspath = jarPath;
        }
        return compileClasspath;
    }
}
