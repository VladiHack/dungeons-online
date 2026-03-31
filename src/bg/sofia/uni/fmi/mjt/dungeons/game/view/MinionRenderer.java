package bg.sofia.uni.fmi.mjt.dungeons.game.view;

import bg.sofia.uni.fmi.mjt.dungeons.constants.TextConstants;
import bg.sofia.uni.fmi.mjt.dungeons.game.minion.Minion;
import bg.sofia.uni.fmi.mjt.dungeons.game.stats.Stats;

public final class MinionRenderer {

    private static final String HEADER = "=== Minion ===";
    private static final String LEVEL_LABEL = "Level: ";
    private static final String HEALTH_LABEL = "Health: ";
    private static final String ATTACK_LABEL = "Attack: ";
    private static final String DEFENSE_LABEL = "Defense: ";
    private static final String HEALTH_SEPARATOR = " / ";

    private MinionRenderer() {
    }

    public static String render(Minion minion) {
        StringBuilder sb = new StringBuilder();
        Stats stats = minion.getStats();

        sb.append(HEADER).append(TextConstants.NEW_LINE);
        sb.append(LEVEL_LABEL).append(minion.getLevel())
                .append(TextConstants.NEW_LINE)
                .append(TextConstants.NEW_LINE);

        sb.append(HEALTH_LABEL)
                .append(stats.health().getCurrent())
                .append(HEALTH_SEPARATOR)
                .append(stats.health().getMax())
                .append(TextConstants.NEW_LINE);

        sb.append(ATTACK_LABEL)
                .append(stats.attack().getCurrent())
                .append(TextConstants.NEW_LINE);

        sb.append(DEFENSE_LABEL)
                .append(stats.defense().getCurrent());

        return sb.toString();
    }
}
