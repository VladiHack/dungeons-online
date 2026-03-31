package bg.sofia.uni.fmi.mjt.dungeons.game.exception;

public abstract class GameException extends RuntimeException {

    protected GameException(String message) {
        super(message);
    }

    protected GameException(String message, Throwable cause) {
        super(message, cause);
    }
}

