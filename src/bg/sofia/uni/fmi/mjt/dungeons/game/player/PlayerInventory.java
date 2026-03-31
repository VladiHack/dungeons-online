package bg.sofia.uni.fmi.mjt.dungeons.game.player;

import bg.sofia.uni.fmi.mjt.dungeons.constants.player.BackpackConstants;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.weapon.Weapon;

import java.util.Optional;

public class PlayerInventory {

    private final Backpack backpack = new Backpack(BackpackConstants.PLAYER_BACKPACK_CAPACITY);
    private Weapon primaryWeapon;
    private Item pendingItem;

    public Backpack backpack() {
        return backpack;
    }

    public Optional<Weapon> primaryWeapon() {
        return Optional.ofNullable(primaryWeapon);
    }

    public void equipWeapon(Weapon weapon) {
        this.primaryWeapon = weapon;
    }

    public void unequipWeaponIfEquipped(Item item) {
        if (primaryWeapon != null && primaryWeapon.equals(item)) {
            primaryWeapon = null;
        }
    }

    public void receivePendingItem(Item item) {
        this.pendingItem = item;
    }

    public Optional<Item> peekPendingItem() {
        return Optional.ofNullable(pendingItem);
    }

    public Optional<Item> returnPendingItem() {
        Item item = pendingItem;
        pendingItem = null;
        return Optional.ofNullable(item);
    }

}

