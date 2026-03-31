package bg.sofia.uni.fmi.mjt.dungeons.game.view;

import bg.sofia.uni.fmi.mjt.dungeons.game.map.GameMap;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;
import bg.sofia.uni.fmi.mjt.dungeons.game.entity.Actor;

import java.util.Set;

import static bg.sofia.uni.fmi.mjt.dungeons.constants.map.GameMapConstants.CELL_SEPARATOR;

public final class MapRenderer {

    private MapRenderer() {
    }

    public static String render(GameMap map) {
        StringBuilder sb = new StringBuilder();

        for (int r = 0; r < map.rows(); r++) {
            for (int c = 0; c < map.cols(); c++) {
                Position pos = new Position(r, c);
                sb.append(renderCell(map, pos)).append(CELL_SEPARATOR);
            }
            sb.append(System.lineSeparator());
        }

        return sb.toString();
    }

    private static char renderCell(GameMap map, Position pos) {
        Set<Actor> actors = map.getActorsAt(pos);
        if (!actors.isEmpty()) {
            Actor actor = actors.iterator().next();
            return ActorRenderer.renderSymbol(actor);
        }
        return map.getCell(pos).render();
    }
}
