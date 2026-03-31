package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

import bg.sofia.uni.fmi.mjt.dungeons.game.exception.CombatStateException;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.InvalidItemTypeException;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.PlayerInteractionException;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.potion.Potion;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.weapon.Weapon;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;

import java.util.Optional;

public final class PlayerValidator {

    private PlayerValidator() {
    }

    public static void validateNotInCombat(Player player) {
        if (player.isInCombat()) {
            throw new CombatStateException(PlayerValidationError.ACTION_NOT_ALLOWED_IN_COMBAT.message());
        }
    }

    public static void validateWeapon(Item item) {
        if (!(item instanceof Weapon)) {
            throw new InvalidItemTypeException(PlayerValidationError.INVALID_WEAPON.message());
        }
    }

    public static void validatePotion(Item item) {
        if (!(item instanceof Potion)) {
            throw new InvalidItemTypeException( PlayerValidationError.INVALID_POTION.message());
        }
    }

    public static void validateNotSamePlayer(Player self, Player other) {
        if (self == other) {
            throw new PlayerInteractionException( PlayerValidationError.SAME_PLAYER_INTERACTION.message());
        }
    }

    public static void validateHasPendingItem(Optional<Item> pending) {
        if (pending.isEmpty()) {
            throw new IllegalStateException( PlayerValidationError.NO_PENDING_ITEM.message());
        }
    }
}
