package bg.sofia.uni.fmi.mjt.dungeons.game.exception;

public class PlayerAlreadyExistsException extends GameException {

    public PlayerAlreadyExistsException(String message) {
        super(message);
    }

    public PlayerAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }
}

