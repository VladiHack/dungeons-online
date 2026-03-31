package bg.sofia.uni.fmi.mjt.dungeons.game.item.potion;

import bg.sofia.uni.fmi.mjt.dungeons.constants.item.potion.PotionNameFormatter;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;

public class HealthPotion extends Potion {

    public HealthPotion(int amount) {
        super(PotionNameFormatter.format(PotionType.HEALTH, amount), amount);
    }

    @Override
    public void applyTo(Player player) {
        player.getStats().health().increase(getAmount());
    }
}
