package bg.sofia.uni.fmi.mjt.dungeons.game.view;

import bg.sofia.uni.fmi.mjt.dungeons.game.entity.ActorVisitor;
import bg.sofia.uni.fmi.mjt.dungeons.game.minion.Minion;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;

public final class ActorInspectRenderer implements ActorVisitor {

    private final StringBuilder sb = new StringBuilder();

    @Override
    public void visit(Player player) {
        sb.append(PlayerRenderer.render(player)).append(System.lineSeparator());
    }

    @Override
    public void visit(Minion minion) {
        sb.append(MinionRenderer.render(minion)).append(System.lineSeparator());
    }

    public String render() {
        return sb.toString();
    }
}
