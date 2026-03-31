package bg.sofia.uni.fmi.mjt.dungeons.game.map;

import bg.sofia.uni.fmi.mjt.dungeons.constants.map.DirectionConstants;

public enum Direction {

    UP(-1, 0),
    DOWN(1, 0),
    LEFT(0, -1),
    RIGHT(0, 1);

    private final int dRow;
    private final int dCol;

    Direction(int dRow, int dCol) {
        this.dRow = dRow;
        this.dCol = dCol;
    }

    public Position nextPosition(Position p) {
        return new Position(p.row() + dRow, p.col() + dCol);
    }

    public static Direction fromString(String dir) {
        return switch (dir.toLowerCase()) {
            case DirectionConstants.UP -> UP;
            case DirectionConstants.DOWN -> DOWN;
            case DirectionConstants.LEFT -> LEFT;
            case DirectionConstants.RIGHT -> RIGHT;
            default -> throw new IllegalArgumentException(
                    DirectionConstants.INVALID_DIRECTION
            );
        };
    }
}
