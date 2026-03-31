package bg.sofia.uni.fmi.mjt.dungeons.game.view;

import bg.sofia.uni.fmi.mjt.dungeons.constants.item.weapon.WeaponText;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.weapon.Weapon;

public final class WeaponRenderer {

    private WeaponRenderer() {
    }

    public static String render(Weapon weapon) {
        return weapon.name()
                + WeaponText.OPENING
                + WeaponText.PLUS
                + weapon.attackBonus()
                + WeaponText.ATTACK
                + WeaponText.CLOSING;
    }
}
