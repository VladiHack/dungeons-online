package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

import bg.sofia.uni.fmi.mjt.dungeons.game.exception.CombatStateException;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.InvalidItemTypeException;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.PlayerInteractionException;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.potion.Potion;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.weapon.Weapon;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PlayerValidatorTest {

    @Test
    void validateNotInCombat_shouldThrowException_whenPlayerIsInCombat() {
        Player player = mock(Player.class);
        when(player.isInCombat()).thenReturn(true);

        assertThrows(
                CombatStateException.class,
                () -> PlayerValidator.validateNotInCombat(player),
                "Expected exception when player is in combat"
        );
    }

    @Test
    void validateNotInCombat_shouldNotThrow_whenPlayerIsNotInCombat() {
        Player player = mock(Player.class);
        when(player.isInCombat()).thenReturn(false);

        assertDoesNotThrow(
                () -> PlayerValidator.validateNotInCombat(player),
                "Expected no exception when player is not in combat"
        );
    }

    @Test
    void validateWeapon_shouldThrowException_whenItemIsNotWeapon() {
        Item item = mock(Item.class);

        assertThrows(
                InvalidItemTypeException.class,
                () -> PlayerValidator.validateWeapon(item),
                "Expected exception when item is not a weapon"
        );
    }

    @Test
    void validateWeapon_shouldNotThrow_whenItemIsWeapon() {
        Item weapon = mock(Weapon.class);

        assertDoesNotThrow(
                () -> PlayerValidator.validateWeapon(weapon),
                "Expected no exception when item is a weapon"
        );
    }

    @Test
    void validatePotion_shouldThrowException_whenItemIsNotPotion() {
        Item item = mock(Item.class);

        assertThrows(
                InvalidItemTypeException.class,
                () -> PlayerValidator.validatePotion(item),
                "Expected exception when item is not a potion"
        );
    }

    @Test
    void validatePotion_shouldNotThrow_whenItemIsPotion() {
        Item potion = mock(Potion.class);

        assertDoesNotThrow(
                () -> PlayerValidator.validatePotion(potion),
                "Expected no exception when item is a potion"
        );
    }

    @Test
    void validateNotSamePlayer_shouldThrowException_whenSamePlayer() {
        Player player = mock(Player.class);

        assertThrows(
                PlayerInteractionException.class,
                () -> PlayerValidator.validateNotSamePlayer(player, player),
                "Expected exception when interacting with same player"
        );
    }

    @Test
    void validateNotSamePlayer_shouldNotThrow_whenDifferentPlayers() {
        Player p1 = mock(Player.class);
        Player p2 = mock(Player.class);

        assertDoesNotThrow(
                () -> PlayerValidator.validateNotSamePlayer(p1, p2),
                "Expected no exception when players are different"
        );
    }

    @Test
    void validateHasPendingItem_shouldThrowException_whenPendingIsEmpty() {
        assertThrows(
                IllegalStateException.class,
                () -> PlayerValidator.validateHasPendingItem(Optional.empty()),
                "Expected exception when pending item is empty"
        );
    }

    @Test
    void validateHasPendingItem_shouldNotThrow_whenPendingExists() {
        Item item = mock(Item.class);

        assertDoesNotThrow(
                () -> PlayerValidator.validateHasPendingItem(Optional.of(item)),
                "Expected no exception when pending item exists"
        );
    }
}
