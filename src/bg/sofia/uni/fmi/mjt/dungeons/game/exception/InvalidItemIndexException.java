package bg.sofia.uni.fmi.mjt.dungeons.game.exception;

public class InvalidItemIndexException extends GameException {
    public InvalidItemIndexException(String message) {
        super(message);
    }

    public InvalidItemIndexException(String message, Throwable cause) {
        super(message, cause);
    }
}

