package bg.sofia.uni.fmi.mjt.dungeons.game.generator;

import bg.sofia.uni.fmi.mjt.dungeons.constants.formula.SpellFormula;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.spell.Spell;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.spell.SpellType;

import java.util.Random;

public class SpellGenerator {

    private static final Random RANDOM = new Random();

    public Spell generate(int playerLevel) {
        SpellType type = generateRandomSpellType();

        int levelRequirement = calculateLevelRequirement(playerLevel);
        int damage = calculateDamage(levelRequirement);
        int manaCost = calculateManaCost(damage);

        return new Spell(
                type.displayName(),
                levelRequirement,
                manaCost,
                damage
        );
    }

    private SpellType generateRandomSpellType() {
        SpellType[] values = SpellType.values();
        return values[RANDOM.nextInt(values.length)];
    }

    private int calculateLevelRequirement(int playerLevel) {
        return playerLevel
                + RANDOM.nextInt(SpellFormula.LEVEL_REQUIREMENT_RANDOM_RANGE);
    }

    private int calculateDamage(int levelRequirement) {
        return SpellFormula.BASE_DAMAGE
                + levelRequirement * SpellFormula.DAMAGE_PER_LEVEL;
    }

    private int calculateManaCost(int damage) {
        return SpellFormula.BASE_MANA_COST
                + damage / SpellFormula.MANA_COST_DIVISOR;
    }
}
