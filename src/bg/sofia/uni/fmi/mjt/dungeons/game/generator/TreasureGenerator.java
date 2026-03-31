package bg.sofia.uni.fmi.mjt.dungeons.game.generator;

import bg.sofia.uni.fmi.mjt.dungeons.constants.formula.TreasureFormula;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;

import java.util.Random;

public class TreasureGenerator {

    private static final Random RANDOM = new Random();

    private final WeaponGenerator weaponGenerator = new WeaponGenerator();
    private final SpellGenerator spellGenerator = new SpellGenerator();
    private final PotionGenerator potionGenerator = new PotionGenerator();

    public Item generate(int playerLevel) {
        int roll = RANDOM.nextInt(TreasureFormula.ROLL_BOUND);

        if (roll < TreasureFormula.WEAPON_CHANCE_UPPER_BOUND) {
            return weaponGenerator.generate(playerLevel);

        } else if (roll < TreasureFormula.SPELL_CHANCE_UPPER_BOUND) {
            return spellGenerator.generate(playerLevel);

        } else if (roll < TreasureFormula.HEALTH_POTION_CHANCE_UPPER_BOUND) {
            return potionGenerator.generateHealthPotion();

        } else {
            return potionGenerator.generateManaPotion();
        }
    }
}
