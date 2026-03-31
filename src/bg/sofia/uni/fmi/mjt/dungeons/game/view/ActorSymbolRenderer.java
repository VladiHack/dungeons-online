package bg.sofia.uni.fmi.mjt.dungeons.game.view;

import bg.sofia.uni.fmi.mjt.dungeons.constants.map.GameMapConstants;
import bg.sofia.uni.fmi.mjt.dungeons.game.entity.ActorVisitor;
import bg.sofia.uni.fmi.mjt.dungeons.game.entity.ActorVisitor;
import bg.sofia.uni.fmi.mjt.dungeons.game.minion.Minion;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;

public final class ActorSymbolRenderer implements ActorVisitor {

    private char symbol;

    @Override
    public void visit(Player player) {
        symbol = Character.forDigit(player.getId(), GameMapConstants.PLAYER_ID_RADIX);
    }

    @Override
    public void visit(Minion minion) {
        symbol = GameMapConstants.MINION_SYMBOL;
    }

    public char render() {
        return symbol;
    }
}
