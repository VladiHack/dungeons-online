package bg.sofia.uni.fmi.mjt.dungeons.game.player;

import bg.sofia.uni.fmi.mjt.dungeons.constants.validation.ValidationMessageTemplates;
import bg.sofia.uni.fmi.mjt.dungeons.constants.validation.ValidationSubjects;
import bg.sofia.uni.fmi.mjt.dungeons.game.entity.Actor;
import bg.sofia.uni.fmi.mjt.dungeons.game.entity.ActorVisitor;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.BackpackValidationException;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.potion.Potion;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.spell.Spell;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.weapon.Weapon;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;
import bg.sofia.uni.fmi.mjt.dungeons.game.stats.Stats;
import bg.sofia.uni.fmi.mjt.dungeons.game.validator.ArgumentValidator;
import bg.sofia.uni.fmi.mjt.dungeons.game.validator.BackpackValidationError;
import bg.sofia.uni.fmi.mjt.dungeons.game.validator.PlayerValidator;
import bg.sofia.uni.fmi.mjt.dungeons.game.view.BackpackRenderer;

import java.util.Optional;

public class Player implements Actor {
    private static final int DEAD_HEALTH_THRESHOLD = 0;

    private final int id;
    private Position position;
    private boolean inCombat;

    private DeathCause lastDeathCause = DeathCause.UNKNOWN;
    private Integer lastKillerId;

    private final PlayerStats stats;
    private final PlayerInventory inventory;
    private final PlayerProgression progression;
    private final PlayerCombat combat;

    public Player(int id) {
        this.id = ArgumentValidator.requirePositive(id,
                ValidationSubjects.PLAYER_ID + ValidationMessageTemplates.MUST_BE_POSITIVE);
        this.stats = new PlayerStats();
        this.inventory = new PlayerInventory();
        this.progression = new PlayerProgression(stats);
        this.combat = new PlayerCombat(stats, inventory, progression);
    }

    @Override
    public Position currentPosition() {
        return position;
    }

    @Override
    public void setPosition(Position position) {
        ArgumentValidator.requireNonNull(position,
                ValidationSubjects.POSITION + ValidationMessageTemplates.MUST_NOT_BE_NULL);
        this.position = position;
    }

    public boolean isAtSamePosition(Player other) {
        ArgumentValidator.requireNonNull(other,
                ValidationSubjects.PLAYER + ValidationMessageTemplates.MUST_NOT_BE_NULL);
        return isAt(other.currentPosition());
    }

    public boolean isAt(Position position) {
        ArgumentValidator.requireNonNull(position,
                ValidationSubjects.POSITION + ValidationMessageTemplates.MUST_NOT_BE_NULL);
        return this.position.equals(position);
    }

    @Override
    public void accept(ActorVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public Stats getStats() {
        return stats.raw();
    }

    @Override
    public boolean isDead() {
        return stats.raw().health().getCurrent() <= DEAD_HEALTH_THRESHOLD;
    }

    @Override
    public void takeDamage(int damage) {
        stats.raw().health().decrease(damage);
    }

    @Override
    public boolean isAlive() {
        return !stats.raw().health().isEmpty();
    }

    public void receivePendingItem(Item item) {
        ArgumentValidator.requireNonNull(item,
                ValidationSubjects.ITEM + ValidationMessageTemplates.MUST_NOT_BE_NULL);
        inventory.receivePendingItem(item);
    }

    public Optional<Item> peekPendingItem() {
        return inventory.peekPendingItem();
    }

    public void discardPendingItem() {
        PlayerValidator.validateHasPendingItem(inventory.peekPendingItem());
        inventory.returnPendingItem();
    }

    public void replacePendingItemAt(int backpackIndex) {
        PlayerValidator.validateHasPendingItem(inventory.peekPendingItem());
        PlayerValidator.validateNotInCombat(this);

        Item pending = inventory.peekPendingItem().get();

        inventory.backpack().removeItemAt(backpackIndex);
        inventory.backpack().addItem(pending);
        inventory.returnPendingItem();
    }

    public Optional<Item> dropRandomItem() {
        return inventory.backpack().dropRandomItem();
    }

    public void receiveItem(Item item) {
        ArgumentValidator.requireNonNull(item,
                ValidationSubjects.ITEM + ValidationMessageTemplates.MUST_NOT_BE_NULL);
        try {
            inventory.backpack().addItem(item);
        } catch (BackpackValidationException e) {
            if (BackpackValidationError.FULL.message().equals(e.getMessage())) {
                inventory.receivePendingItem(item);
            } else {
                throw e;
            }
        }
    }

    public Item giveItem(int backpackIndex) {
        return inventory.backpack().removeItemAt(backpackIndex);
    }

    public void tradeItemTo(Player other, int backpackIndex) {
        PlayerValidator.validateNotInCombat(this);

        ArgumentValidator.requireNonNull(other,
                ValidationSubjects.PLAYER + ValidationMessageTemplates.MUST_NOT_BE_NULL);
        PlayerValidator.validateNotSamePlayer(this, other);

        Item item = peekItemAt(backpackIndex);
        inventory.unequipWeaponIfEquipped(item);
        item = giveItem(backpackIndex);
        other.receiveItem(item);

    }

    public Item peekItemAt(int backpackIndex) {
        return inventory.backpack().getItemAt(backpackIndex);
    }

    public Weapon equipWeaponAt(int backpackIndex) {
        PlayerValidator.validateNotInCombat(this);

        Item item = peekItemAt(backpackIndex);
        PlayerValidator.validateWeapon(item);

        inventory.equipWeapon((Weapon) item);
        return (Weapon) item;
    }

    public String renderBackpack() {
        return BackpackRenderer.render(inventory.backpack());
    }

    public int getId() {
        return id;
    }

    public boolean isInCombat() {
        return inCombat;
    }

    public void enterCombat() {
        inCombat = true;
    }

    public void leaveCombat() {
        inCombat = false;
    }

    public int getLevel() {
        return progression.getLevel();
    }

    public int getExperience() {
        return progression.getExperience();
    }

    public int getExperienceForNextLevel() {
        return progression.experienceForNextLevel();
    }

    public void gainExperience(int exp) {
        ArgumentValidator.requirePositive(exp,
                ValidationSubjects.EXPERIENCE + ValidationMessageTemplates.MUST_BE_POSITIVE);
        progression.gainExperience(exp);
    }

    public void resetExperience() {
        progression.resetExperience();
    }

    public int getTotalAttack() {
        return combat.getTotalAttack();
    }

    public Optional<Spell> castStrongestSpell() {
        return combat.castStrongestSpell();
    }

    public void usePotion(Potion potion) {
        ArgumentValidator.requireNonNull(potion,
                ValidationSubjects.POTION + ValidationMessageTemplates.MUST_NOT_BE_NULL);

        potion.applyTo(this);
    }

    public Potion usePotionAt(int backpackIndex) {
        PlayerValidator.validateNotInCombat(this);

        Item item = peekItemAt(backpackIndex);
        PlayerValidator.validatePotion(item);

        Potion potion = (Potion) item;

        usePotion(potion);
        inventory.backpack().removeItemAt(backpackIndex);

        return potion;
    }

    public PlayerStats stats() {
        return stats;
    }

    public void restore() {
        stats.restore();
    }

    public PlayerInventory inventory() {
        return inventory;
    }

    public DeathCause getLastDeathCause() {
        return lastDeathCause;
    }

    public Integer getLastKillerId() {
        return lastKillerId;
    }

    public void markKilledByPlayer(Player killer) {
        ArgumentValidator.requireNonNull(killer,
                ValidationSubjects.PLAYER + ValidationMessageTemplates.MUST_NOT_BE_NULL);

        this.lastDeathCause = DeathCause.PLAYER;
        this.lastKillerId = killer.getId();
    }

    public void markKilledByMinion() {
        this.lastDeathCause = DeathCause.MINION;
        this.lastKillerId = null;
    }

    public void clearDeathInfo() {
        this.lastDeathCause = DeathCause.UNKNOWN;
        this.lastKillerId = null;
    }

    public boolean hasDeathInfo() {
        return lastDeathCause != DeathCause.UNKNOWN;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Player other)) return false;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
