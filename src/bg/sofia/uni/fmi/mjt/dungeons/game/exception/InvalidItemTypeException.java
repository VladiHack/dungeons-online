package bg.sofia.uni.fmi.mjt.dungeons.game.exception;

public class InvalidItemTypeException extends GameException {
    public InvalidItemTypeException(String message) {
        super(message);
    }

    public InvalidItemTypeException(String message, Throwable cause) {
        super(message, cause);
    }
}
