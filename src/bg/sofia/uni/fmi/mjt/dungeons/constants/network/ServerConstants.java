package bg.sofia.uni.fmi.mjt.dungeons.constants.network;

public final class ServerConstants {

    private ServerConstants() {
    }

    public static final int MAX_EXECUTOR_THREADS = 10;
    public static final String SERVER_THREAD_NAME = "Server Thread";

    public static final String ERROR_LOG_FILE = "logs/server-errors.log";

    public static final String LOG_SEPARATOR =
            "========================================";

    public static final String LOG_TIME_LABEL = "Time: ";
    public static final String LOG_CONTEXT_LABEL = "Context: ";
    public static final String LOG_EXCEPTION_LABEL = "Exception: ";
    public static final String LOG_MESSAGE_LABEL = "Message: ";
    public static final String LOG_STACKTRACE_LABEL = "Stacktrace:";

}

