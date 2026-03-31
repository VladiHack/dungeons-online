package bg.sofia.uni.fmi.mjt.dungeons.game.view;

import bg.sofia.uni.fmi.mjt.dungeons.constants.map.PositionText;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;

public final class PositionRenderer {

    private PositionRenderer() {
    }

    public static String render(Position position) {
        return PositionText.ROW_LABEL
                + position.row()
                + PositionText.SEPARATOR
                + PositionText.COLUMN_LABEL
                + position.col();
    }
}
