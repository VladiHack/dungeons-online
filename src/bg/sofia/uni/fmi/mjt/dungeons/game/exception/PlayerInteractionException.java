package bg.sofia.uni.fmi.mjt.dungeons.game.exception;

public class PlayerInteractionException extends GameException {
    public PlayerInteractionException(String message) {
        super(message);
    }

    public PlayerInteractionException(String message, Throwable cause) {
        super(message, cause);
    }
}

