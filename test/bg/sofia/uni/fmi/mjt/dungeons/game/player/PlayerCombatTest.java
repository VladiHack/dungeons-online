package bg.sofia.uni.fmi.mjt.dungeons.game.player;

import bg.sofia.uni.fmi.mjt.dungeons.game.item.spell.Spell;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.weapon.Weapon;
import bg.sofia.uni.fmi.mjt.dungeons.game.stats.StatAttribute;
import bg.sofia.uni.fmi.mjt.dungeons.game.stats.Stats;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PlayerCombatTest {

    @Mock
    private PlayerStats stats;

    @Mock
    private PlayerInventory inventory;

    @Mock
    private PlayerProgression progression;

    @Mock
    private Backpack backpack;

    @Mock
    private Stats rawStats;

    @Mock
    private StatAttribute mana;

    private PlayerCombat combat;

    @BeforeEach
    void setUp() {
        combat = new PlayerCombat(stats, inventory, progression);
    }

    @Test
    void getTotalAttack_shouldReturnBaseAttack_whenNoWeaponIsEquipped() {
        when(stats.baseAttack()).thenReturn(10);
        when(inventory.primaryWeapon()).thenReturn(Optional.empty());

        int result = combat.getTotalAttack();

        assertEquals(
                10,
                result,
                "Expected base attack when no weapon is equipped"
        );
    }

    @Test
    void getTotalAttack_shouldReturnBasePlusWeaponBonus_whenWeaponIsEquipped() {
        when(stats.baseAttack()).thenReturn(10);

        Weapon weapon = mock(Weapon.class);
        when(weapon.attackBonus()).thenReturn(5);
        when(inventory.primaryWeapon()).thenReturn(Optional.of(weapon));

        int result = combat.getTotalAttack();

        assertEquals(
                15,
                result,
                "Expected total attack to include weapon attack bonus"
        );
    }

    @Test
    void castStrongestSpell_shouldReturnEmpty_whenNoSpellsInBackpack() {
        when(inventory.backpack()).thenReturn(backpack);
        when(backpack.getItems()).thenReturn(List.of());

        Optional<Spell> result = combat.castStrongestSpell();

        assertEquals(
                Optional.empty(),
                result,
                "Expected empty Optional when no spells are present in backpack"
        );
    }

    @Test
    void castStrongestSpell_shouldReturnEmpty_whenNotEnoughMana() {
        Spell spell = mock(Spell.class);

        when(spell.manaCost()).thenReturn(50);
        when(spell.levelRequirement()).thenReturn(1);

        when(inventory.backpack()).thenReturn(backpack);
        when(backpack.getItems()).thenReturn(List.of(spell));
        when(progression.getLevel()).thenReturn(5);

        when(stats.raw()).thenReturn(rawStats);
        when(rawStats.mana()).thenReturn(mana);
        when(mana.getCurrent()).thenReturn(10);

        Optional<Spell> result = combat.castStrongestSpell();

        assertEquals(
                Optional.empty(),
                result,
                "Expected empty Optional when player does not have enough mana"
        );
    }

    @Test
    void castStrongestSpell_shouldReturnEmpty_whenLevelIsTooLow() {
        Spell spell = mock(Spell.class);

        when(spell.levelRequirement()).thenReturn(5);

        when(inventory.backpack()).thenReturn(backpack);
        when(backpack.getItems()).thenReturn(List.of(spell));
        when(progression.getLevel()).thenReturn(1);

        Optional<Spell> result = combat.castStrongestSpell();

        assertEquals(
                Optional.empty(),
                result,
                "Expected empty Optional when player level is too low for the spell"
        );
    }

    @Test
    void castStrongestSpell_shouldReturnStrongestSpell_whenMultipleValidSpellsExist() {
        Spell weakSpell = mock(Spell.class);
        Spell strongSpell = mock(Spell.class);

        when(weakSpell.damage()).thenReturn(10);
        when(weakSpell.manaCost()).thenReturn(10);
        when(weakSpell.levelRequirement()).thenReturn(1);

        when(strongSpell.damage()).thenReturn(50);
        when(strongSpell.manaCost()).thenReturn(20);
        when(strongSpell.levelRequirement()).thenReturn(1);

        when(inventory.backpack()).thenReturn(backpack);
        when(backpack.getItems()).thenReturn(List.of(weakSpell, strongSpell));
        when(progression.getLevel()).thenReturn(10);

        when(stats.raw()).thenReturn(rawStats);
        when(rawStats.mana()).thenReturn(mana);
        when(mana.getCurrent()).thenReturn(100);

        Optional<Spell> result = combat.castStrongestSpell();

        assertEquals(
                strongSpell,
                result.orElse(null),
                "Expected strongest spell to be returned based on damage"
        );
    }

    @Test
    void castStrongestSpell_shouldConsumeManaAndRemoveSpell_whenSpellIsCast() {
        Spell spell = mock(Spell.class);

        when(spell.manaCost()).thenReturn(20);
        when(spell.levelRequirement()).thenReturn(1);

        when(inventory.backpack()).thenReturn(backpack);
        when(backpack.getItems()).thenReturn(List.of(spell));
        when(progression.getLevel()).thenReturn(5);

        when(stats.raw()).thenReturn(rawStats);
        when(rawStats.mana()).thenReturn(mana);
        when(mana.getCurrent()).thenReturn(50);

        Optional<Spell> result = combat.castStrongestSpell();

        verify(mana).decrease(20);
        verify(backpack).removeItem(spell);

        assertEquals(
                spell,
                result.orElse(null),
                "Expected spell to be returned and resources to be consumed"
        );
    }
}
