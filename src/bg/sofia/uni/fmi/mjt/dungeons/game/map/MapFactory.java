package bg.sofia.uni.fmi.mjt.dungeons.game.map;

import bg.sofia.uni.fmi.mjt.dungeons.constants.game.GameConstants;

import java.util.Random;

public final class MapFactory {

    private static final Random RANDOM = new Random();

    private MapFactory() {
    }

    public static GameMap createRandomMap() {
        CellType[][] cells = new CellType[GameConstants.MAP_ROWS][GameConstants.MAP_COLS];

        for (int r = 0; r < GameConstants.MAP_ROWS; r++) {
            for (int c = 0; c < GameConstants.MAP_COLS; c++) {
                cells[r][c] = randomCellType();
            }
        }

        return new GameMap(cells);
    }

    private static CellType randomCellType() {
        int roll = RANDOM.nextInt(GameConstants.TOTAL_PERCENTAGE);

        if (roll < GameConstants.EMPTY_CHANCE) {
            return CellType.EMPTY;
        }

        if (roll < GameConstants.EMPTY_CHANCE + GameConstants.WALL_CHANCE) {
            return CellType.WALL;
        }

        return CellType.TREASURE;
    }
}
