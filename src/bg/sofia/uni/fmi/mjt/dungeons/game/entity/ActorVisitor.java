package bg.sofia.uni.fmi.mjt.dungeons.game.entity;

import bg.sofia.uni.fmi.mjt.dungeons.game.minion.Minion;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;

public interface ActorVisitor {
    void visit(Player player);

    void visit(Minion minion);
}

