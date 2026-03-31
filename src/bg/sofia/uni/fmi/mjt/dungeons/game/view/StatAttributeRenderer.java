package bg.sofia.uni.fmi.mjt.dungeons.game.view;

import bg.sofia.uni.fmi.mjt.dungeons.game.stats.StatAttribute;

public final class StatAttributeRenderer {
    public static String render(StatAttribute attr) {
        return attr.getCurrent() + "/" + attr.getMax();
    }
}

