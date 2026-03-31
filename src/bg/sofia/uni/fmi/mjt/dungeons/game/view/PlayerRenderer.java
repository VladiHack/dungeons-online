package bg.sofia.uni.fmi.mjt.dungeons.game.view;

import bg.sofia.uni.fmi.mjt.dungeons.constants.TextConstants;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.weapon.Weapon;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;
import bg.sofia.uni.fmi.mjt.dungeons.game.stats.Stats;

public final class PlayerRenderer {

    private static final String TOP_BORDER = "╔══════════════════════════╗";
    private static final String TITLE = "║        HERO STATS        ║";
    private static final String SEPARATOR = "╠══════════════════════════╣";
    private static final String BOTTOM_BORDER = "╚══════════════════════════╝";

    private static final String ID_LABEL = "ID        : ";
    private static final String LEVEL_LABEL = "Level     : ";
    private static final String EXPERIENCE_LABEL = "Experience: ";
    private static final String HEALTH_LABEL = "Health    : ";
    private static final String MANA_LABEL = "Mana      : ";
    private static final String ATTACK_LABEL = "Attack    : ";
    private static final String DEFENSE_LABEL = "Defense   : ";
    private static final String WEAPON_LABEL = "Weapon    : ";
    private static final String NONE = "None";
    private static final String WEAPON_BONUS_PREFIX = " (+";
    private static final String WEAPON_BONUS_SUFFIX = ")";

    private PlayerRenderer() {
    }

    public static String render(Player player) {
        StringBuilder sb = new StringBuilder();
        Stats stats = player.stats().raw();
        Weapon weapon = player.inventory().primaryWeapon().orElse(null);

        appendHeader(sb);
        appendBasicInfo(sb, player);
        appendStats(sb, stats);
        appendWeaponInfo(sb, weapon);
        appendFooter(sb, stats);

        return sb.toString();
    }

    private static void appendHeader(StringBuilder sb) {
        sb.append(TOP_BORDER).append(TextConstants.NEW_LINE);
        sb.append(TITLE).append(TextConstants.NEW_LINE);
        sb.append(SEPARATOR).append(TextConstants.NEW_LINE);
    }

    private static void appendBasicInfo(StringBuilder sb, Player player) {
        sb.append(ID_LABEL).append(player.getId()).append(TextConstants.NEW_LINE);
        sb.append(LEVEL_LABEL).append(player.getLevel()).append(TextConstants.NEW_LINE);
        sb.append(EXPERIENCE_LABEL)
                .append(player.getExperience())
                .append("/")
                .append(player.getExperienceForNextLevel())
                .append(TextConstants.NEW_LINE);

        sb.append(SEPARATOR).append(TextConstants.NEW_LINE);
    }

    private static void appendStats(StringBuilder sb, Stats stats) {
        sb.append(HEALTH_LABEL).append(stats.health().render()).append(TextConstants.NEW_LINE);
        sb.append(MANA_LABEL).append(stats.mana().render()).append(TextConstants.NEW_LINE);
        sb.append(ATTACK_LABEL).append(stats.attack().render()).append(TextConstants.NEW_LINE);
    }

    private static void appendWeaponInfo(StringBuilder sb, Weapon weapon) {
        sb.append(WEAPON_LABEL);

        if (weapon == null) {
            sb.append(NONE);
        } else {
            sb.append(weapon.getName())
                    .append(WEAPON_BONUS_PREFIX)
                    .append(weapon.attackBonus())
                    .append(WEAPON_BONUS_SUFFIX);
        }

        sb.append(TextConstants.NEW_LINE);
    }

    private static void appendFooter(StringBuilder sb, Stats stats) {
        sb.append(DEFENSE_LABEL)
                .append(stats.defense().render())
                .append(TextConstants.NEW_LINE);

        sb.append(BOTTOM_BORDER);
    }
}
