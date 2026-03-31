package bg.sofia.uni.fmi.mjt.dungeons.constants.item.potion;

import bg.sofia.uni.fmi.mjt.dungeons.game.item.potion.PotionType;

public final class PotionNameFormatter {

    private PotionNameFormatter() {
    }

    public static String format(PotionType type, int amount) {
        return type.displayName() + " (" + amount + ") ";
    }
}
