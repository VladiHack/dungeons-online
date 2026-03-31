package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

import bg.sofia.uni.fmi.mjt.dungeons.game.exception.InvalidMoveException;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.GameMap;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;

public class EmptyCellValidator implements MoveValidator {

    @Override
    public void validate(GameMap map, Position pos) {
        if (!map.isEmptyCell(pos)) {
            throw new InvalidMoveException(MoveBlockReason.NOT_EMPTY.message());
        }
    }
}

