package bg.sofia.uni.fmi.mjt.dungeons.game.exception;

public class PlayerAlreadyAliveException extends GameException {
    public PlayerAlreadyAliveException(String message) {
        super(message);
    }

    public PlayerAlreadyAliveException(String message, Throwable cause) {
        super(message, cause);
    }
}
