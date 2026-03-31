package bg.sofia.uni.fmi.mjt.dungeons.game.view;

import bg.sofia.uni.fmi.mjt.dungeons.constants.TextConstants;
import bg.sofia.uni.fmi.mjt.dungeons.game.entity.Actor;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;

import java.util.Set;

public final class ActorRenderer {
    private static final String ALONE_HERE_MESSAGE = "You are alone here.";
    private static final String SEE_HERE_PREFIX = "You see here:";

    private ActorRenderer() {
    }

    public static char renderSymbol(Actor actor) {
        ActorSymbolRenderer renderer = new ActorSymbolRenderer();
        actor.accept(renderer);
        return renderer.render();
    }

    public static String renderActorsInCell(Set<Actor> actors, Player viewer) {
        if (actors.size() <= 1) {
            return ALONE_HERE_MESSAGE;
        }

        ActorInspectRenderer visitor = new ActorInspectRenderer();

        for (Actor actor : actors) {
            if (actor.equals(viewer)) {
                continue;
            }
            actor.accept(visitor);
        }

        return SEE_HERE_PREFIX + TextConstants.NEW_LINE + visitor.render();
    }

    public static String renderActors(Set<Actor> actors) {
        ActorInspectRenderer visitor = new ActorInspectRenderer();

        for (Actor actor : actors) {
            actor.accept(visitor);
        }

        return visitor.render();
    }
}
