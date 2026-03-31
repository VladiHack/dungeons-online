package bg.sofia.uni.fmi.mjt.dungeons.game.map;

import bg.sofia.uni.fmi.mjt.dungeons.game.entity.Actor;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class GameMap {
    private static final int FIRST_ROW_INDEX = 0;

    private final CellType[][] cells;
    private final Map<Position, Set<Actor>> actorsAt = new HashMap<>();
    private final Set<Position> positionsLockedForCombat = new HashSet<>();

    public GameMap(CellType[][] cells) {
        this.cells = cells;
    }

    public int rows() {
        return cells.length;
    }

    public int cols() {
        return cells[FIRST_ROW_INDEX].length;
    }

    public CellType getCell(Position pos) {
        return cells[pos.row()][pos.col()];
    }

    public Set<Actor> getActorsAt(Position pos) {
        return Set.copyOf(actorsAt.getOrDefault(pos, Set.of()));
    }

    public void placeActor(Actor actor, Position pos) {
        actorsAt.computeIfAbsent(pos, p -> new HashSet<>()).add(actor);
        actor.setPosition(pos);
    }

    public void moveActor(Actor actor, Position newPos) {
        Position oldPos = actor.currentPosition();

        Set<Actor> oldSet = actorsAt.get(oldPos);
        if (oldSet != null) {
            oldSet.remove(actor);
            if (oldSet.isEmpty()) {
                actorsAt.remove(oldPos);
            }
        }

        actorsAt.computeIfAbsent(newPos, p -> new HashSet<>()).add(actor);

        actor.setPosition(newPos);
    }

    public void removeActor(Actor actor) {
        Position pos = actor.currentPosition();
        Set<Actor> set = actorsAt.get(pos);
        if (set != null) {
            set.remove(actor);
            if (set.isEmpty()) {
                actorsAt.remove(pos);
            }
        }
    }

    public void removeTreasure(Position pos) {
        if (getCell(pos) == CellType.TREASURE) {
            cells[pos.row()][pos.col()] = CellType.EMPTY;
        }
    }

    public boolean isEmptyCell(Position pos) {
        return getCell(pos) == CellType.EMPTY;
    }

    public boolean tryLockPositionForCombat(Position pos) {
        if (positionsLockedForCombat.contains(pos)) {
            return false;
        }
        positionsLockedForCombat.add(pos);
        return true;
    }

    public void unlockPositionFromCombat(Position pos) {
        positionsLockedForCombat.remove(pos);
    }

    public boolean isPositionLockedForCombat(Position pos) {
        return positionsLockedForCombat.contains(pos);
    }

    public boolean isWall(Position pos) {
        return getCell(pos) == CellType.WALL;
    }

    public boolean isTreasure(Position pos) {
        return getCell(pos) == CellType.TREASURE;
    }
}
