package bg.sofia.uni.fmi.mjt.dungeons.game.generator;

import bg.sofia.uni.fmi.mjt.dungeons.constants.formula.WeaponFormula;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.weapon.Weapon;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.weapon.WeaponType;

import java.util.Random;

public class WeaponGenerator {

    private static final Random RANDOM = new Random();

    public Weapon generate(int playerLevel) {
        WeaponType type = generateRandomWeaponType();

        int levelRequirement = calculateLevelRequirement(playerLevel);
        int attackBonus = calculateAttackBonus(levelRequirement);

        return new Weapon(
                type.name(),
                levelRequirement,
                attackBonus
        );
    }

    private WeaponType generateRandomWeaponType() {
        WeaponType[] values = WeaponType.values();
        return values[RANDOM.nextInt(values.length)];
    }

    private int calculateLevelRequirement(int playerLevel) {
        return playerLevel
                + RANDOM.nextInt(WeaponFormula.LEVEL_REQUIREMENT_RANDOM_RANGE);
    }

    private int calculateAttackBonus(int levelRequirement) {
        return WeaponFormula.BASE_ATTACK_BONUS
                + levelRequirement * WeaponFormula.ATTACK_BONUS_PER_LEVEL;
    }
}
