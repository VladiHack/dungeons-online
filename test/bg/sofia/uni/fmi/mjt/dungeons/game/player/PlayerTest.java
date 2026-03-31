package bg.sofia.uni.fmi.mjt.dungeons.game.player;

import bg.sofia.uni.fmi.mjt.dungeons.constants.player.BackpackConstants;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.CombatStateException;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.InvalidItemTypeException;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.PlayerInteractionException;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.potion.Potion;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.weapon.Weapon;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

public class PlayerTest {
    @Test
    void isAtSamePosition_shouldReturnTrue_whenPlayersAreOnSamePosition() {
        Player p1 = new Player(1);
        Player p2 = new Player(2);

        Position pos = new Position(1, 1);
        p1.setPosition(pos);
        p2.setPosition(pos);

        boolean result = p1.isAtSamePosition(p2);

        assertTrue(
                result,
                "Expected players to be at the same position"
        );
    }

    @Test
    void isAtSamePosition_shouldThrowException_whenOtherPlayerIsNull() {
        Player player = new Player(1);

        assertThrows(
                IllegalArgumentException.class,
                () -> player.isAtSamePosition(null),
                "Expected exception when other player is null"
        );
    }


    @Test
    void isAt_shouldThrowException_whenPositionIsNull() {
        Player player = new Player(1);

        assertThrows(
                IllegalArgumentException.class,
                () -> player.isAt(null),
                "Expected exception when position is null"
        );
    }

    @Test
    void isDead_shouldReturnTrue_whenHealthIsZero() {
        Player player = new Player(1);

        player.takeDamage(Integer.MAX_VALUE);

        assertTrue(
                player.isDead(),
                "Expected player to be dead when health reaches zero"
        );
    }

    @Test
    void receiveItem_shouldThrowException_whenItemIsNull() {
        Player player = new Player(1);

        assertThrows(
                IllegalArgumentException.class,
                () -> player.receiveItem(null),
                "Expected exception when receiving null item"
        );
    }

    @Test
    void receiveItem_shouldCreatePendingItem_whenBackpackIsFull() {
        Player player = new Player(1);

        for (int i = 0; i < BackpackConstants.PLAYER_BACKPACK_CAPACITY; i++) {
            player.receiveItem(mock(Item.class));
        }

        Item extraItem = mock(Item.class);
        player.receiveItem(extraItem);

        assertTrue(
                player.peekPendingItem().isPresent(),
                "Expected pending item when backpack is full"
        );
    }

    @Test
    void receiveItem_shouldAddItemToBackpack_whenThereIsSpace() {
        Player player = new Player(1);
        Item item = mock(Item.class);

        player.receiveItem(item);

        assertEquals(
                item,
                player.peekItemAt(1),
                "Expected item to be added directly to backpack"
        );
    }

    @Test
    void discardPendingItem_shouldRemovePendingItem_whenPendingItemExists() {
        Player player = new Player(1);

        for (int i = 0; i < BackpackConstants.PLAYER_BACKPACK_CAPACITY; i++) {
            player.receiveItem(mock(Item.class));
        }

        player.receiveItem(mock(Item.class));
        player.discardPendingItem();

        assertTrue(
                player.peekPendingItem().isEmpty(),
                "Expected pending item to be discarded"
        );
    }

    @Test
    void discardPendingItem_shouldThrowException_whenNoPendingItemExists() {
        Player player = new Player(1);

        assertThrows(
                IllegalStateException.class,
                player::discardPendingItem,
                "Expected exception when discarding without pending item"
        );
    }

    @Test
    void replacePendingItemAt_shouldReplaceItemInBackpack_whenBackpackIsFull() {
        Player player = new Player(1);

        for (int i = 0; i < BackpackConstants.PLAYER_BACKPACK_CAPACITY; i++) {
            player.receiveItem(mock(Item.class));
        }

        Item pendingItem = mock(Item.class);
        player.receiveItem(pendingItem);

        player.replacePendingItemAt(1);

        assertEquals(
                pendingItem,
                player.peekItemAt(BackpackConstants.PLAYER_BACKPACK_CAPACITY),
                "Expected pending item to be placed at the last backpack position"
        );
    }

    @Test
    void replacePendingItemAt_shouldThrowException_whenNoPendingItemExists() {
        Player player = new Player(1);

        assertThrows(
                IllegalStateException.class,
                () -> player.replacePendingItemAt(1),
                "Expected exception when replacing without pending item"
        );
    }

    @Test
    void replacePendingItemAt_shouldThrowException_whenPlayerIsInCombat() {
        Player player = new Player(1);

        for (int i = 0; i < BackpackConstants.PLAYER_BACKPACK_CAPACITY; i++) {
            player.receiveItem(mock(Item.class));
        }

        player.receiveItem(mock(Item.class));
        player.enterCombat();

        assertThrows(
                CombatStateException.class,
                () -> player.replacePendingItemAt(1),
                "Expected exception when replacing item during combat"
        );
    }

    @Test
    void tradeItemTo_shouldTransferItemToOtherPlayer_whenPlayersAreDifferent() {
        Player giver = new Player(1);
        Player receiver = new Player(2);

        Item item = mock(Item.class);
        giver.receiveItem(item);

        giver.tradeItemTo(receiver, 1);

        assertEquals(
                item,
                receiver.peekItemAt(1),
                "Expected item to be transferred to other player"
        );
    }

    @Test
    void tradeItemTo_shouldThrowException_whenTradingWithSelf() {
        Player player = new Player(1);
        player.receiveItem(mock(Item.class));

        assertThrows(
                PlayerInteractionException.class,
                () -> player.tradeItemTo(player, 1),
                "Expected exception when player tries to trade item to himself"
        );
    }

    @Test
    void tradeItemTo_shouldThrowException_whenOtherPlayerIsNull() {
        Player player = new Player(1);
        player.receiveItem(mock(Item.class));

        assertThrows(
                IllegalArgumentException.class,
                () -> player.tradeItemTo(null, 1),
                "Expected exception when trading with null player"
        );
    }

    @Test
    void tradeItemTo_shouldThrowException_whenPlayerIsInCombat() {
        Player giver = new Player(1);
        Player receiver = new Player(2);

        giver.receiveItem(mock(Item.class));
        giver.enterCombat();

        assertThrows(
                CombatStateException.class,
                () -> giver.tradeItemTo(receiver, 1),
                "Expected exception when trading during combat"
        );
    }

    @Test
    void equipWeaponAt_shouldReturnWeapon_whenWeaponIsValid() {
        Player player = new Player(1);
        Weapon weapon = mock(Weapon.class);

        player.receiveItem(weapon);

        Weapon equipped = player.equipWeaponAt(1);

        assertEquals(
                weapon,
                equipped,
                "Expected weapon to be equipped and returned"
        );
    }

    @Test
    void equipWeaponAt_shouldThrowException_whenItemIsNotWeapon() {
        Player player = new Player(1);
        Item item = mock(Item.class);
        player.receiveItem(item);

        assertThrows(
                InvalidItemTypeException.class,
                () -> player.equipWeaponAt(1),
                "Expected exception when trying to equip non-weapon item"
        );
    }


    @Test
    void usePotionAt_shouldRemovePotionFromBackpack_whenPotionIsUsed() {
        Player player = new Player(1);
        Potion potion = mock(Potion.class);

        player.receiveItem(potion);
        player.usePotionAt(1);

        assertTrue(
                player.inventory().backpack().isEmpty(),
                "Expected potion to be removed after use"
        );
    }

    @Test
    void usePotionAt_shouldThrowException_whenItemIsNotPotion() {
        Player player = new Player(1);
        Item item = mock(Item.class);
        player.receiveItem(item);

        assertThrows(
                InvalidItemTypeException.class,
                () -> player.usePotionAt(1),
                "Expected exception when trying to use non-potion item"
        );
    }

    @Test
    void usePotionAt_shouldThrowException_whenPlayerIsInCombat() {
        Player player = new Player(1);
        Potion potion = mock(Potion.class);

        player.receiveItem(potion);
        player.enterCombat();

        assertThrows(
                CombatStateException.class,
                () -> player.usePotionAt(1),
                "Expected exception when using potion during combat"
        );
    }

    @Test
    void gainExperience_shouldIncreaseExperience_whenExperienceIsPositive() {
        Player player = new Player(1);

        player.gainExperience(10);

        assertEquals(
                10,
                player.getExperience(),
                "Expected experience to increase after gaining experience"
        );
    }

    @Test
    void gainExperience_shouldThrowException_whenExperienceIsNegative() {
        Player player = new Player(1);

        assertThrows(
                IllegalArgumentException.class,
                () -> player.gainExperience(-1),
                "Expected exception when experience is negative"
        );
    }

    @Test
    void isAlive_shouldReturnFalse_whenHealthIsZero() {
        Player player = new Player(1);

        player.takeDamage(Integer.MAX_VALUE);

        assertFalse(player.isAlive(), "Expected player to not be alive when health is zero");
    }

    @Test
    void markKilledByPlayer_shouldSetDeathInfo_whenKillerIsValid() {
        Player dead = new Player(1);
        Player killer = new Player(2);

        dead.markKilledByPlayer(killer);

        assertTrue(
                dead.hasDeathInfo(),
                "Expected death info to be present after being killed by player"
        );
    }

    @Test
    void markKilledByPlayer_shouldSetDeathCauseToPlayer_whenCalled() {
        Player dead = new Player(1);
        Player killer = new Player(2);

        dead.markKilledByPlayer(killer);

        assertEquals(
                DeathCause.PLAYER,
                dead.getLastDeathCause(),
                "Expected death cause to be PLAYER"
        );
    }

    @Test
    void markKilledByPlayer_shouldSetKillerId_whenCalled() {
        Player dead = new Player(1);
        Player killer = new Player(2);

        dead.markKilledByPlayer(killer);

        assertEquals(
                killer.getId(),
                dead.getLastKillerId(),
                "Expected killer id to match killer player id"
        );
    }

    @Test
    void markKilledByPlayer_shouldThrowException_whenKillerIsNull() {
        Player dead = new Player(1);

        assertThrows(
                IllegalArgumentException.class,
                () -> dead.markKilledByPlayer(null),
                "Expected exception when killer is null"
        );
    }

    @Test
    void markKilledByMinion_shouldSetDeathInfo_whenCalled() {
        Player dead = new Player(1);

        dead.markKilledByMinion();

        assertTrue(
                dead.hasDeathInfo(),
                "Expected death info to be present after being killed by minion"
        );
    }

    @Test
    void markKilledByMinion_shouldSetDeathCauseToMinion_whenCalled() {
        Player dead = new Player(1);

        dead.markKilledByMinion();

        assertEquals(
                DeathCause.MINION,
                dead.getLastDeathCause(),
                "Expected death cause to be MINION"
        );
    }

    @Test
    void markKilledByMinion_shouldClearKillerId_whenCalled() {
        Player dead = new Player(1);

        dead.markKilledByMinion();

        assertNull(dead.getLastKillerId(), "Expected killer id to be null when killed by minion");
    }

    @Test
    void clearDeathInfo_shouldRemoveDeathInfo_whenCalled() {
        Player dead = new Player(1);
        Player killer = new Player(2);

        dead.markKilledByPlayer(killer);
        dead.clearDeathInfo();

        assertFalse(
                dead.hasDeathInfo(),
                "Expected no death info after clearing it"
        );
    }

    @Test
    void clearDeathInfo_shouldSetDeathCauseToUnknown_whenCalled() {
        Player dead = new Player(1);
        Player killer = new Player(2);

        dead.markKilledByPlayer(killer);
        dead.clearDeathInfo();

        assertEquals(
                DeathCause.UNKNOWN,
                dead.getLastDeathCause(),
                "Expected death cause to be UNKNOWN after clearing death info"
        );
    }

}
