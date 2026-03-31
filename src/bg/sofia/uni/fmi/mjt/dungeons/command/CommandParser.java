package bg.sofia.uni.fmi.mjt.dungeons.command;

public final class CommandParser {

    private CommandParser() {
    }

    public static int parseInt(String value, String errorMessage) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
}
