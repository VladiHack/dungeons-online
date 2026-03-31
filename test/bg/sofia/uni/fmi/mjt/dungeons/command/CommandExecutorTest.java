package bg.sofia.uni.fmi.mjt.dungeons.command;

import bg.sofia.uni.fmi.mjt.dungeons.constants.CombatMessages;
import bg.sofia.uni.fmi.mjt.dungeons.constants.ErrorMessages;
import bg.sofia.uni.fmi.mjt.dungeons.constants.ItemMessages;
import bg.sofia.uni.fmi.mjt.dungeons.constants.MovementMessages;
import bg.sofia.uni.fmi.mjt.dungeons.constants.PendingItemMessages;
import bg.sofia.uni.fmi.mjt.dungeons.constants.SystemMessages;
import bg.sofia.uni.fmi.mjt.dungeons.constants.TextConstants;
import bg.sofia.uni.fmi.mjt.dungeons.constants.TradeMessages;
import bg.sofia.uni.fmi.mjt.dungeons.constants.command.UsageMessages;
import bg.sofia.uni.fmi.mjt.dungeons.constants.command.CommandNames;
import bg.sofia.uni.fmi.mjt.dungeons.constants.player.BackpackConstants;
import bg.sofia.uni.fmi.mjt.dungeons.game.entity.Actor;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.potion.Potion;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.weapon.Weapon;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;
import bg.sofia.uni.fmi.mjt.dungeons.game.state.InMemoryGameState;
import bg.sofia.uni.fmi.mjt.dungeons.game.view.ActorRenderer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CommandExecutorTest {

    @Mock
    private InMemoryGameState gameState;

    private CommandExecutor executor;

    @BeforeEach
    void setUp() {
        executor = new CommandExecutor(gameState);
    }

    @Test
    void execute_shouldReturnMustJoinFirst_whenPlayerIsNullAndCommandIsNotJoin() {
        Command command = new Command("move", new String[]{"up"});

        CommandResult result = executor.execute(command, null);

        assertEquals(
                SystemMessages.MUST_JOIN_FIRST,
                result.message(),
                "Expected MUST_JOIN_FIRST message when player is null and command is not JOIN"
        );
    }

    @Test
    void execute_shouldReturnPendingItemBlockedMessage_whenPlayerHasPendingItemAndCommandIsNotAllowed() {
        Player player = new Player(1);

        for (int i = 0; i <= BackpackConstants.PLAYER_BACKPACK_CAPACITY; i++) {
            Item item = mock(Item.class);
            player.receiveItem(item);
        }

        Item pendingItem = player.peekPendingItem()
                .orElseThrow(() -> new IllegalStateException(
                        "Test setup failed: pending item was not created"
                ));

        when(pendingItem.getName()).thenReturn("PendingSword");

        Command command = new Command("move", new String[]{"north"});

        CommandResult result = executor.execute(command, player);

        assertEquals(
                PendingItemMessages.BACKPACK_FULL_HEADER + TextConstants.NEW_LINE +
                        PendingItemMessages.PENDING_ITEM_PREFIX + "PendingSword" + TextConstants.NEW_LINE +
                        PendingItemMessages.ACTION_HINT,
                result.message(),
                "Expected pending item blocked message when player has a pending item and executes a non-pending command"
        );
    }

    @Test
    void execute_shouldReturnAlreadyJoined_whenJoinCommandIsExecutedByExistingPlayer() {
        Player existingPlayer = new Player(1);
        Command command = new Command(CommandNames.JOIN, new String[]{"2"});

        CommandResult result = executor.execute(command, existingPlayer);

        assertEquals(
                SystemMessages.ALREADY_JOINED,
                result.message(),
                "Expected ALREADY_JOINED message when join command is executed by an existing player"
        );
    }

    @Test
    void execute_shouldReturnJoinedMessageAndNewPlayer_whenJoinCommandIsExecutedByNullPlayer() {
        Command command = new Command(CommandNames.JOIN, new String[]{"5"});

        CommandResult result = executor.execute(command, null);

        assertEquals(
                SystemMessages.JOINED_AS_PLAYER + 5,
                result.message(),
                "Expected JOINED_AS_PLAYER message with correct player id when join is successful"
        );
    }

    @Test
    void execute_shouldReturnMoveUsageMessage_whenMoveCommandHasInvalidArgumentsCount() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.MOVE, new String[0]);

        CommandResult result = executor.execute(command, player);

        assertEquals(
                UsageMessages.MOVE,
                result.message(),
                "Expected MOVE usage message when move command has invalid number of arguments"
        );
    }

    @Test
    void execute_shouldMovePlayerAndReturnMovedMessage_whenMoveCommandIsValid() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.MOVE, new String[]{"up"});

        CommandResult result = executor.execute(command, player);

        assertEquals(
                MovementMessages.MOVED_PREFIX + 1 + MovementMessages.MOVED_MIDDLE + "up",
                result.message(),
                "Expected moved message when move command is executed successfully"
        );

        verify(gameState).move(player, "up");
    }

    @Test
    void execute_shouldReturnAttackUsageMessage_whenAttackCommandHasInvalidArgumentsCount() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.ATTACK, new String[0]);

        CommandResult result = executor.execute(command, player);

        assertEquals(
                UsageMessages.ATTACK,
                result.message(),
                "Expected ATTACK usage message when attack command has invalid number of arguments"
        );
    }

    @Test
    void execute_shouldAttackTargetAndReturnAttackedMessage_whenAttackCommandIsValid() {
        Player attacker = new Player(1);
        Command command = new Command(CommandNames.ATTACK, new String[]{"2"});

        CommandResult result = executor.execute(command, attacker);

        assertEquals(
                CombatMessages.ATTACKED_PLAYER + 2,
                result.message(),
                "Expected ATTACKED_PLAYER message when attack command is executed successfully"
        );

        verify(gameState).attack(attacker, 2);
    }

    @Test
    void execute_shouldReturnErrorMessage_whenAttackTargetIdIsNotNumber() {
        Player attacker = new Player(1);
        Command command = new Command(CommandNames.ATTACK, new String[]{"abc"});

        CommandResult result = executor.execute(command, attacker);

        assertEquals(
                ErrorMessages.PLAYER_ID_NOT_NUMBER,
                result.message(),
                "Expected error message when attack target id is not a number"
        );
    }

    @Test
    void execute_shouldReturnInspectUsageMessage_whenInspectCommandHasInvalidArgumentsCount() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.INSPECT, new String[0]);

        CommandResult result = executor.execute(command, player);

        assertEquals(
                UsageMessages.INSPECT,
                result.message(),
                "Expected INSPECT usage message when inspect command has invalid number of arguments"
        );
    }

    @Test
    void execute_shouldReturnNothingToInspectMessage_whenInspectFindsNoActors() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.INSPECT, new String[]{"up"});

        when(gameState.inspectInDirection(player, "up"))
                .thenReturn(Set.of());

        CommandResult result = executor.execute(command, player);

        assertEquals(
                ErrorMessages.NOTHING_TO_INSPECT,
                result.message(),
                "Expected NOTHING_TO_INSPECT message when inspect finds no actors"
        );
    }

    @Test
    void execute_shouldReturnRenderedActors_whenInspectFindsActors() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.INSPECT, new String[]{"left"});

        Actor actor = mock(Actor.class);
        Set<Actor> actors = Set.of(actor);

        when(gameState.inspectInDirection(player, "left"))
                .thenReturn(actors);

        CommandResult result = executor.execute(command, player);

        assertEquals(
                ActorRenderer.renderActors(actors),
                result.message(),
                "Expected rendered actors when inspect finds actors"
        );
    }

    @Test
    void execute_shouldReturnEquipUsageMessage_whenEquipCommandHasInvalidArgumentsCount() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.EQUIP, new String[0]);

        CommandResult result = executor.execute(command, player);

        assertEquals(
                UsageMessages.EQUIP,
                result.message(),
                "Expected EQUIP usage message when equip command has invalid number of arguments"
        );
    }

    @Test
    void execute_shouldReturnErrorMessage_whenEquipIndexIsNotNumber() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.EQUIP, new String[]{"abc"});

        CommandResult result = executor.execute(command, player);

        assertEquals(
                ErrorMessages.INDEX_NOT_NUMBER,
                result.message(),
                "Expected error message when equip index is not a number"
        );
    }

    @Test
    void execute_shouldEquipWeaponAndReturnEquippedMessage_whenEquipCommandIsValid() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.EQUIP, new String[]{"0"});

        Weapon weapon = mock(Weapon.class);
        when(weapon.getName()).thenReturn("Sword");
        when(gameState.equip(player, 0)).thenReturn(weapon);

        CommandResult result = executor.execute(command, player);

        assertEquals(
                CombatMessages.EQUIPPED_WEAPON + "Sword",
                result.message(),
                "Expected equipped weapon message when equip command is successful"
        );

        verify(gameState).equip(player, 0);
    }

    @Test
    void execute_shouldReturnUseUsageMessage_whenUseCommandHasInvalidArgumentsCount() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.USE, new String[0]);

        CommandResult result = executor.execute(command, player);

        assertEquals(
                UsageMessages.USE,
                result.message(),
                "Expected USE usage message when use command has invalid number of arguments"
        );
    }

    @Test
    void execute_shouldReturnErrorMessage_whenUseIndexIsNotNumber() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.USE, new String[]{"abc"});

        CommandResult result = executor.execute(command, player);

        assertEquals(
                ErrorMessages.ITEM_INDEX_NOT_NUMBER,
                result.message(),
                "Expected error message when use index is not a number"
        );
    }

    @Test
    void execute_shouldUsePotionAndReturnDrankMessage_whenUseCommandIsValid() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.USE, new String[]{"0"});

        Potion potion = mock(Potion.class);
        when(gameState.usePotion(player, 0)).thenReturn(potion);

        CommandResult result = executor.execute(command, player);

        assertEquals(
                ItemMessages.DRANK_POTION + potion,
                result.message(),
                "Expected DRANK_POTION message when use command is successful"
        );

        verify(gameState).usePotion(player, 0);
    }

    @Test
    void execute_shouldReturnNoPendingItemMessage_whenPlayerHasNoPendingItem() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.PENDING, new String[0]);

        CommandResult result = executor.execute(command, player);

        assertEquals(
                ErrorMessages.NO_PENDING_ITEM,
                result.message(),
                "Expected NO_PENDING_ITEM message when player has no pending item"
        );
    }

    @Test
    void execute_shouldReturnPendingItemMessage_whenPlayerHasPendingItem() {
        Player player = new Player(1);

        for (int i = 0; i <= BackpackConstants.PLAYER_BACKPACK_CAPACITY; i++) {
            Item item = mock(Item.class);
            player.receiveItem(item);
        }

        Item pendingItem = player.peekPendingItem()
                .orElseThrow(() -> new IllegalStateException(
                        "Test setup failed: pending item was not created"
                ));

        when(pendingItem.getName()).thenReturn("PendingSword");

        Command command = new Command(CommandNames.PENDING, new String[0]);

        CommandResult result = executor.execute(command, player);

        assertEquals(
                PendingItemMessages.PENDING_ITEM_PREFIX + "PendingSword",
                result.message(),
                "Expected pending item message when player has a pending item"
        );
    }

    @Test
    void execute_shouldDiscardPendingItemAndReturnDiscardedMessage_whenDiscardCommandIsExecuted() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.DISCARD, new String[0]);

        CommandResult result = executor.execute(command, player);

        assertEquals(
                PendingItemMessages.DISCARDED,
                result.message(),
                "Expected DISCARDED message when discard command is executed"
        );

        verify(gameState).discardPendingItem(player);
    }

    @Test
    void execute_shouldReturnReplaceUsageMessage_whenReplaceCommandHasInvalidArgumentsCount() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.REPLACE, new String[0]);

        CommandResult result = executor.execute(command, player);

        assertEquals(
                UsageMessages.REPLACE,
                result.message(),
                "Expected REPLACE usage message when arguments count is invalid"
        );
    }

    @Test
    void execute_shouldReturnIndexNotNumberMessage_whenReplaceIndexIsNotNumber() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.REPLACE, new String[]{"abc"});

        CommandResult result = executor.execute(command, player);

        assertEquals(
                ErrorMessages.INDEX_NOT_NUMBER,
                result.message(),
                "Expected INDEX_NOT_NUMBER message when replace index is not a number"
        );
    }

    @Test
    void execute_shouldReplacePendingItemAndReturnAddedToBackpackMessage_whenReplaceCommandIsValid() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.REPLACE, new String[]{"0"});

        CommandResult result = executor.execute(command, player);

        assertEquals(
                PendingItemMessages.ADDED_TO_BACKPACK,
                result.message(),
                "Expected ADDED_TO_BACKPACK message when replace command is valid"
        );

        verify(gameState).replacePendingItem(player, 0);
    }

    @Test
    void execute_shouldReturnTradeUsageMessage_whenTradeCommandHasInvalidArgumentsCount() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.TRADE, new String[]{"2"});

        CommandResult result = executor.execute(command, player);

        assertEquals(
                UsageMessages.TRADE,
                result.message(),
                "Expected TRADE usage message when arguments count is invalid"
        );
    }

    @Test
    void execute_shouldReturnPlayerIdNotNumberMessage_whenTradeTargetIdIsNotNumber() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.TRADE, new String[]{"abc", "0"});

        CommandResult result = executor.execute(command, player);

        assertEquals(
                ErrorMessages.PLAYER_ID_NOT_NUMBER,
                result.message(),
                "Expected PLAYER_ID_NOT_NUMBER message when trade target id is not a number"
        );
    }

    @Test
    void execute_shouldReturnIndexNotNumberMessage_whenTradeItemIndexIsNotNumber() {
        Player player = new Player(1);
        Command command = new Command(CommandNames.TRADE, new String[]{"2", "xyz"});

        CommandResult result = executor.execute(command, player);

        assertEquals(
                ErrorMessages.INDEX_NOT_NUMBER,
                result.message(),
                "Expected INDEX_NOT_NUMBER message when trade item index is not a number"
        );
    }

    @Test
    void execute_shouldTradeItemAndReturnTradedMessage_whenTradeCommandIsValid() {
        Player player = new Player(1);
        Player targetPlayer = new Player(2);

        when(gameState.getPlayerById(2)).thenReturn(targetPlayer);

        Command command = new Command(CommandNames.TRADE, new String[]{"2", "0"});

        CommandResult result = executor.execute(command, player);

        assertEquals(
                TradeMessages.TRADED_ITEM_TO_PLAYER + 2,
                result.message(),
                "Expected traded item message when trade command is valid"
        );

        verify(gameState).tradeItem(player, targetPlayer, 0);
    }

    @Test
    void execute_shouldReturnPlayerDeathMessage_whenPlayerWasKilledByPlayer() {
        Player player = new Player(1);
        Player killer = new Player(2);

        player.markKilledByPlayer(killer);

        Command command = new Command(CommandNames.MAP, new String[0]);

        CommandResult result = executor.execute(command, player);

        assertEquals(
                SystemMessages.SLAIN_BY_PLAYER_PREFIX + 2
                        + SystemMessages.MESSAGE_SUFFIX
                        + TextConstants.NEW_LINE
                        + SystemMessages.DEAD_PLAYER_NOTIFICATION,
                result.message(),
                "Expected player death message when player was killed by another player"
        );
    }

    @Test
    void execute_shouldReturnMinionDeathMessage_whenPlayerWasKilledByMinion() {
        Player player = new Player(1);

        player.markKilledByMinion();

        Command command = new Command(CommandNames.STATS, new String[0]);

        CommandResult result = executor.execute(command, player);

        assertEquals(
                SystemMessages.SLAIN_BY_MINION
                        + TextConstants.NEW_LINE
                        + SystemMessages.DEAD_PLAYER_NOTIFICATION,
                result.message(),
                "Expected minion death message when player was killed by minion"
        );
    }

    @Test
    void execute_shouldCallRespawn_whenCommandIsRespawnAndPlayerIsDead() {
        Player player = new Player(1);
        player.markKilledByMinion();

        Command command = new Command(CommandNames.RESPAWN, new String[0]);

        executor.execute(command, player);

        verify(gameState).respawn(player);
    }


}
