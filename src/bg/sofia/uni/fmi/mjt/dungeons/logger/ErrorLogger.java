package bg.sofia.uni.fmi.mjt.dungeons.logger;

import bg.sofia.uni.fmi.mjt.dungeons.constants.network.ServerConstants;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;

public final class ErrorLogger {

    private ErrorLogger() {
    }

    public static void log(String context, Throwable throwable) {
        try {
            Path logFilePath = prepareLogFile();

            try (PrintWriter writer = createWriter(logFilePath)) {
                writeLog(writer, context, throwable);
            }
        } catch (IOException e) {
            throw new RuntimeException("Log error", e);
        }
    }

    private static Path prepareLogFile() throws IOException {
        Path logFilePath = Path.of(ServerConstants.ERROR_LOG_FILE);
        Path parentDir = logFilePath.getParent();

        if (parentDir != null) {
            Files.createDirectories(parentDir);
        }

        return logFilePath;
    }

    private static PrintWriter createWriter(Path logFilePath) throws IOException {
        return new PrintWriter(
                Files.newBufferedWriter(
                        logFilePath,
                        StandardCharsets.UTF_8,
                        StandardOpenOption.CREATE,
                        StandardOpenOption.APPEND
                )
        );
    }

    private static void writeLog(PrintWriter writer, String context, Throwable throwable) {
        writer.println(ServerConstants.LOG_SEPARATOR);
        writer.println(ServerConstants.LOG_TIME_LABEL + LocalDateTime.now());
        writer.println(ServerConstants.LOG_CONTEXT_LABEL + context);
        writer.println(ServerConstants.LOG_EXCEPTION_LABEL + throwable.getClass().getName());
        writer.println(ServerConstants.LOG_MESSAGE_LABEL + throwable.getMessage());
        writer.println(ServerConstants.LOG_STACKTRACE_LABEL);

        writer.println(stackTraceToString(throwable));
    }

    private static String stackTraceToString(Throwable throwable) {
        StringWriter stackTraceWriter = new StringWriter();
        throwable.printStackTrace(new PrintWriter(stackTraceWriter));
        return stackTraceWriter.toString();
    }

}
