package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

import bg.sofia.uni.fmi.mjt.dungeons.game.exception.InvalidMoveException;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.GameMap;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;

public class OccupiedValidator implements MoveValidator {

    @Override
    public void validate(GameMap map, Position pos) {
        if (!map.getActorsAt(pos).isEmpty()) {
            throw new InvalidMoveException(MoveBlockReason.OCCUPIED.message());
        }
    }
}
