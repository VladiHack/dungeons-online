package bg.sofia.uni.fmi.mjt.dungeons.game.exception;

public class InvalidMoveException extends GameException {
    public InvalidMoveException(String message) {
        super(message);
    }

    public InvalidMoveException(String message, Throwable cause) {
        super(message, cause);
    }
}
