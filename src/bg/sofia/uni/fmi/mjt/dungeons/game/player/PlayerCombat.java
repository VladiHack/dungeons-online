package bg.sofia.uni.fmi.mjt.dungeons.game.player;

import bg.sofia.uni.fmi.mjt.dungeons.game.item.spell.Spell;

import java.util.Optional;

public class PlayerCombat {

    private final PlayerStats stats;
    private final PlayerInventory inventory;
    private final PlayerProgression progression;

    public PlayerCombat(PlayerStats stats, PlayerInventory inventory, PlayerProgression progression) {
        this.stats = stats;
        this.inventory = inventory;
        this.progression = progression;
    }

    public int getTotalAttack() {
        int attack = stats.baseAttack();

        return inventory.primaryWeapon()
                .map(w -> attack + w.attackBonus())
                .orElse(attack);
    }

    public Optional<Spell> castStrongestSpell() {
        Optional<Spell> spellOpt = inventory.backpack().getItems().stream()
                .filter(item -> item instanceof Spell)
                .map(item -> (Spell) item)
                .filter(spell -> progression.getLevel() >= spell.levelRequirement())
                .filter(spell -> stats.raw().mana().getCurrent() >= spell.manaCost())
                .max((a, b) -> Integer.compare(a.damage(), b.damage()));

        if (spellOpt.isEmpty()) {
            return Optional.empty();
        }

        Spell spell = spellOpt.get();

        stats.raw().mana().decrease(spell.manaCost());
        inventory.backpack().removeItem(spell);

        return Optional.of(spell);
    }

}

