package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

public enum MoveBlockReason {
    OUT_OF_BOUNDS("You are not allowed to move out of the map's boundaries"),
    WALL("You are not allowed to step on WALL cells"),
    OCCUPIED("Cell is occupied"),
    NOT_EMPTY("Cell is not empty");

    private final String message;

    MoveBlockReason(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}
