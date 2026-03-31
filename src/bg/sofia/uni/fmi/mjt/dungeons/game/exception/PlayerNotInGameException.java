package bg.sofia.uni.fmi.mjt.dungeons.game.exception;

public class PlayerNotInGameException extends GameException {
    public PlayerNotInGameException(String message) {
        super(message);
    }

    public PlayerNotInGameException(String message, Throwable cause) {
        super(message, cause);
    }
}

