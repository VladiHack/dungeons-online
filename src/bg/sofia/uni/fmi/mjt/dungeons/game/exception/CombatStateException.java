package bg.sofia.uni.fmi.mjt.dungeons.game.exception;

public class CombatStateException extends GameException {
    public CombatStateException(String message) {
        super(message);
    }

    public CombatStateException(String message, Throwable cause) {
        super(message, cause);
    }
}

