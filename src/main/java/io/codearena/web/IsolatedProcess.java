package io.codearena.web;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Запускает пользовательский код в отдельной JVM с ограничением памяти.
 * Такой процесс можно принудительно завершить по таймауту, не оставляя
 * бесконечный цикл крутиться внутри процесса приложения.
 */
final class IsolatedProcess {

    private static final String PROPERTIES_LAUNCHER =
        "org.springframework.boot.loader.launch.PropertiesLauncher";

    private IsolatedProcess() {
    }

    static Process start(String mainClass, List<String> args) throws IOException {
        String classpath = System.getProperty("java.class.path", "");
        List<String> command = new ArrayList<>();
        command.add(javaExecutable());
        command.add("-Xmx256m");
        command.add("-XX:+ExitOnOutOfMemoryError");
        command.add("-Dfile.encoding=UTF-8");
        if (runsFromExecutableJar(classpath)) {
            command.add("-Dloader.main=" + mainClass);
            command.add("-cp");
            command.add(classpath);
            command.add(PROPERTIES_LAUNCHER);
        } else {
            command.add("-cp");
            command.add(classpath);
            command.add(mainClass);
        }
        command.addAll(args);
        return new ProcessBuilder(command)
            .redirectOutput(ProcessBuilder.Redirect.DISCARD)
            .redirectError(ProcessBuilder.Redirect.DISCARD)
            .start();
    }

    static void destroy(Process process) {
        if (process == null) {
            return;
        }
        process.descendants().forEach(ProcessHandle::destroyForcibly);
        process.destroyForcibly();
    }

    private static boolean runsFromExecutableJar(String classpath) {
        return classpath != null
            && !classpath.isBlank()
            && !classpath.contains(File.pathSeparator)
            && classpath.endsWith(".jar");
    }

    private static String javaExecutable() {
        Path bin = Path.of(System.getProperty("java.home"), "bin");
        Path windows = bin.resolve("java.exe");
        if (Files.exists(windows)) {
            return windows.toString();
        }
        Path unix = bin.resolve("java");
        if (Files.exists(unix)) {
            return unix.toString();
        }
        return "java";
    }
}
