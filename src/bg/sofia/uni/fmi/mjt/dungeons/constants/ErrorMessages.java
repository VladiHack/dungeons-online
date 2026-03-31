package bg.sofia.uni.fmi.mjt.dungeons.constants;

public final class ErrorMessages {

    private ErrorMessages() {
    }

    public static final String PLAYER_ID_NOT_NUMBER = "Player id must be a number ";
    public static final String INDEX_NOT_NUMBER = "Index must be a number ";
    public static final String ITEM_INDEX_NOT_NUMBER = "Item index must be a number ";

    public static final String PLAYER_NOT_IN_GAME = "Player is not in the game ";
    public static final String PLAYER_ALREADY_EXISTS = "Player already exists ";

    public static final String NOTHING_TO_INSPECT = "Nothing to inspect there ";

    public static final String NO_PENDING_ITEM = "No pending item ";

    public static final String NOT_SAME_POSITION = "Players must be on the same position ";

    public static final String ALREADY_IN_COMBAT = "You are already in combat ";
    public static final String COMBAT_ALREADY_IN_PROGRESS = "Combat already in progress here ";
    public static final String PLAYER_ALREADY_ALIVE = "Player is already alive ";
    public static final String PLAYER_NOT_ALIVE = "Player is not alive ";
    public static final String PLAYER_ID_OUT_OF_RANGE = "Player id must be between %d and %d";

}
