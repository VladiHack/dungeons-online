package bg.sofia.uni.fmi.mjt.dungeons.game.item.potion;

import bg.sofia.uni.fmi.mjt.dungeons.constants.item.potion.PotionNameFormatter;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;

public class ManaPotion extends Potion {

    public ManaPotion(int amount) {
        super(PotionNameFormatter.format(PotionType.MANA, amount), amount);
    }

    @Override
    public void applyTo(Player player) {
        player.getStats().mana().increase(getAmount());
    }
}
