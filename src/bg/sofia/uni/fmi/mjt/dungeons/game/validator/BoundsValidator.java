package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

import bg.sofia.uni.fmi.mjt.dungeons.game.map.GameMap;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.InvalidMoveException;

public class BoundsValidator implements MoveValidator {

    @Override
    public void validate(GameMap map, Position pos) {
        if (pos.row() < 0 || pos.row() >= map.rows()
                || pos.col() < 0 || pos.col() >= map.cols()) {

            throw new InvalidMoveException(MoveBlockReason.OUT_OF_BOUNDS.message());
        }
    }
}
