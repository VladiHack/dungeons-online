package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

public enum PlayerValidationError {

    ACTION_NOT_ALLOWED_IN_COMBAT("Action not allowed during combat"),
    INVALID_WEAPON("You can only equip weapons"),
    INVALID_POTION("You can only use potions"),
    SAME_PLAYER_INTERACTION("Cannot interact with yourself"),
    NO_PENDING_ITEM("No pending item");

    private final String message;

    PlayerValidationError(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}
