package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

public enum BackpackValidationError {

    FULL("Backpack is full"),
    ITEM_NOT_FOUND("Item not found in backpack"),
    INVALID_CAPACITY("Backpack capacity must be positive");

    private final String message;

    BackpackValidationError(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}
