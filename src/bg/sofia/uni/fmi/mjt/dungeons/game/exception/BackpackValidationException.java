package bg.sofia.uni.fmi.mjt.dungeons.game.exception;

public class BackpackValidationException extends GameException {

    public BackpackValidationException(String message) {
        super(message);
    }

    public BackpackValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}