package bg.sofia.uni.fmi.mjt.dungeons.game.view;

import bg.sofia.uni.fmi.mjt.dungeons.constants.TextConstants;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Backpack;

public final class BackpackRenderer {

    private static final String EMPTY_BACKPACK_MESSAGE = "Backpack is empty.";
    private static final String BACKPACK_HEADER = "Items in backpack:";
    private static final String ITEM_SEPARATOR = ". ";

    private BackpackRenderer() {
    }

    public static String render(Backpack backpack) {
        if (backpack.isEmpty()) {
            return EMPTY_BACKPACK_MESSAGE;
        }

        StringBuilder sb = new StringBuilder(BACKPACK_HEADER)
                .append(TextConstants.NEW_LINE);

        int index = 1;
        for (Item item : backpack.getItems()) {
            sb.append(index++)
                    .append(ITEM_SEPARATOR)
                    .append(item.getName())
                    .append(TextConstants.NEW_LINE);
        }

        return sb.toString();
    }
}
