package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

public enum IndexValidationError {

    INVALID_1_BASED_INDEX("Invalid item index");

    private final String message;

    IndexValidationError(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}
