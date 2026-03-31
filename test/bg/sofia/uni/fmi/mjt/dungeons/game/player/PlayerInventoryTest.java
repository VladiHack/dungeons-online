package bg.sofia.uni.fmi.mjt.dungeons.game.player;

import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.weapon.Weapon;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

class PlayerInventoryTest {

    private PlayerInventory inventory;

    @BeforeEach
    void setUp() {
        inventory = new PlayerInventory();
    }

    @Test
    void primaryWeapon_shouldReturnEmptyOptional_whenNoWeaponIsEquipped() {
        Optional<Weapon> result = inventory.primaryWeapon();

        assertEquals(
                Optional.empty(),
                result,
                "Expected empty Optional when no weapon is equipped"
        );
    }

    @Test
    void primaryWeapon_shouldReturnWeapon_whenWeaponIsEquipped() {
        Weapon weapon = mock(Weapon.class);

        inventory.equipWeapon(weapon);

        assertEquals(
                weapon,
                inventory.primaryWeapon().orElse(null),
                "Expected equipped weapon to be returned"
        );
    }

    @Test
    void equipWeapon_shouldReplacePrimaryWeapon_whenCalledMultipleTimes() {
        Weapon firstWeapon = mock(Weapon.class);
        Weapon secondWeapon = mock(Weapon.class);

        inventory.equipWeapon(firstWeapon);
        inventory.equipWeapon(secondWeapon);

        assertEquals(
                secondWeapon,
                inventory.primaryWeapon().orElse(null),
                "Expected last equipped weapon to be set as primary"
        );
    }

    @Test
    void receivePendingItem_shouldStoreItem_whenCalled() {
        Item item = mock(Item.class);

        inventory.receivePendingItem(item);

        assertEquals(
                item,
                inventory.peekPendingItem().orElse(null),
                "Expected pending item to be stored"
        );
    }

    @Test
    void peekPendingItem_shouldReturnEmptyOptional_whenNoPendingItemExists() {
        Optional<Item> result = inventory.peekPendingItem();

        assertEquals(
                Optional.empty(),
                result,
                "Expected empty Optional when no pending item exists"
        );
    }

    @Test
    void returnPendingItem_shouldReturnItemAndClearPendingItem_whenItemExists() {
        Item item = mock(Item.class);

        inventory.receivePendingItem(item);
        Optional<Item> returned = inventory.returnPendingItem();

        assertEquals(
                item,
                returned.orElse(null),
                "Expected returned item to be the pending item"
        );
    }

    @Test
    void returnPendingItem_shouldClearPendingItem_afterReturning() {
        Item item = mock(Item.class);

        inventory.receivePendingItem(item);
        inventory.returnPendingItem();

        assertEquals(
                Optional.empty(),
                inventory.peekPendingItem(),
                "Expected pending item to be cleared after returning it"
        );
    }

    @Test
    void backpack_shouldNeverReturnNull_whenCalled() {
        assertNotNull(
                inventory.backpack(),
                "Expected backpack to be initialized"
        );
    }

    @Test
    void unequipWeaponIfEquipped_shouldClearPrimaryWeapon_whenItemIsEquippedWeapon() {
        Weapon weapon = mock(Weapon.class);

        inventory.equipWeapon(weapon);

        inventory.unequipWeaponIfEquipped(weapon);

        assertEquals(
                Optional.empty(),
                inventory.primaryWeapon(),
                "Expected primary weapon to be cleared when unequipping equipped weapon"
        );
    }

    @Test
    void unequipWeaponIfEquipped_shouldDoNothing_whenItemIsNotEquippedWeapon() {
        Weapon equippedWeapon = mock(Weapon.class);
        Item otherItem = mock(Item.class);

        inventory.equipWeapon(equippedWeapon);

        inventory.unequipWeaponIfEquipped(otherItem);

        assertEquals(
                equippedWeapon,
                inventory.primaryWeapon().orElse(null),
                "Expected primary weapon to remain unchanged when item is not equipped weapon"
        );
    }

}
