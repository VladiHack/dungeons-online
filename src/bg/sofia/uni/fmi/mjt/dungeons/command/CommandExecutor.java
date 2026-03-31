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
import bg.sofia.uni.fmi.mjt.dungeons.constants.command.CommandArgumentIndexes;
import bg.sofia.uni.fmi.mjt.dungeons.constants.command.CommandNames;
import bg.sofia.uni.fmi.mjt.dungeons.constants.command.CommandOperandCounts;
import bg.sofia.uni.fmi.mjt.dungeons.constants.game.GameConstants;
import bg.sofia.uni.fmi.mjt.dungeons.game.entity.Actor;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.GameException;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.potion.Potion;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.weapon.Weapon;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;
import bg.sofia.uni.fmi.mjt.dungeons.game.state.InMemoryGameState;
import bg.sofia.uni.fmi.mjt.dungeons.game.view.ActorRenderer;
import bg.sofia.uni.fmi.mjt.dungeons.game.view.MapRenderer;
import bg.sofia.uni.fmi.mjt.dungeons.game.view.PlayerRenderer;
import bg.sofia.uni.fmi.mjt.dungeons.logger.ErrorContextFormatter;
import bg.sofia.uni.fmi.mjt.dungeons.logger.ErrorLogger;

import java.util.Set;

public class CommandExecutor {

    private final InMemoryGameState gameState;

    public CommandExecutor(InMemoryGameState gameState) {
        this.gameState = gameState;
    }

    public CommandResult execute(Command cmd, Player currentPlayer) {
        if (mustJoinFirst(cmd, currentPlayer)) {
            return new CommandResult(SystemMessages.MUST_JOIN_FIRST, null);
        }

        CommandResult deadPlayerResult = handleDeadPlayer(cmd, currentPlayer);
        if (deadPlayerResult != null) {
            return deadPlayerResult;
        }

        if (hasBlockingPendingItem(cmd, currentPlayer)) {
            return pendingItemBlockedResult(currentPlayer);
        }

        try {
            return executeCommand(cmd, currentPlayer);
        } catch (GameException | IllegalArgumentException | IllegalStateException e) {
            return new CommandResult(e.getMessage(), currentPlayer);
        } catch (RuntimeException e) {
            String context = ErrorContextFormatter.format(cmd, currentPlayer);
            ErrorLogger.log(context, e);

            return new CommandResult(SystemMessages.GENERIC_CLIENT_ERROR, currentPlayer);
        }
    }

    private CommandResult executeCommand(Command cmd, Player currentPlayer) {
        return switch (cmd.command().toLowerCase()) {
            case CommandNames.JOIN -> handleJoin(cmd, currentPlayer);
            case CommandNames.MOVE -> handleMove(cmd, currentPlayer);
            case CommandNames.ATTACK -> handleAttack(cmd, currentPlayer);
            case CommandNames.MAP -> handleMap(currentPlayer);
            case CommandNames.BACKPACK -> handleBackpack(currentPlayer);
            case CommandNames.STATS -> handleStats(currentPlayer);
            case CommandNames.HERE -> handleHere(currentPlayer);
            case CommandNames.INSPECT -> handleInspect(cmd, currentPlayer);
            case CommandNames.EQUIP -> handleEquip(cmd, currentPlayer);
            case CommandNames.USE -> handleUse(cmd, currentPlayer);
            case CommandNames.PENDING -> handlePending(currentPlayer);
            case CommandNames.DISCARD -> handleDiscard(currentPlayer);
            case CommandNames.REPLACE -> handleReplace(cmd, currentPlayer);
            case CommandNames.TRADE -> handleTrade(cmd, currentPlayer);
            case CommandNames.RESPAWN -> handleRespawn(currentPlayer);
            case CommandNames.HELP -> handleHelp(currentPlayer);
            default -> new CommandResult(SystemMessages.UNKNOWN_COMMAND, currentPlayer);
        };
    }

    private boolean mustJoinFirst(Command cmd, Player player) {
        return player == null && !cmd.command().equalsIgnoreCase(CommandNames.JOIN);
    }

    private boolean hasBlockingPendingItem(Command cmd, Player player) {
        return player != null
                && player.peekPendingItem().isPresent()
                && !isPendingItemCommand(cmd.command());
    }

    private CommandResult pendingItemBlockedResult(Player player) {
        Item item = player.peekPendingItem().orElseThrow();

        return new CommandResult(
                PendingItemMessages.BACKPACK_FULL_HEADER + TextConstants.NEW_LINE +
                        PendingItemMessages.PENDING_ITEM_PREFIX + item.getName() + TextConstants.NEW_LINE +
                        PendingItemMessages.ACTION_HINT,
                player
        );
    }

    private CommandResult handleJoin(Command cmd, Player currentPlayer) {
        if (currentPlayer != null) {
            return new CommandResult(SystemMessages.ALREADY_JOINED, currentPlayer);
        }

        Player newPlayer = join(cmd.arguments());
        return new CommandResult(
                SystemMessages.JOINED_AS_PLAYER + newPlayer.getId(),
                newPlayer
        );
    }

    private CommandResult handleMove(Command cmd, Player player) {
        if (cmd.arguments().length != CommandOperandCounts.MOVE) {
            return new CommandResult(UsageMessages.MOVE, player);
        }

        gameState.move(player, cmd.arguments()[CommandArgumentIndexes.FIRST]);

        return new CommandResult(
                MovementMessages.MOVED_PREFIX
                        + player.getId()
                        + MovementMessages.MOVED_MIDDLE
                        + cmd.arguments()[CommandArgumentIndexes.FIRST],
                player
        );
    }

    private CommandResult handleAttack(Command cmd, Player attacker) {
        if (cmd.arguments().length != CommandOperandCounts.ATTACK) {
            return new CommandResult(UsageMessages.ATTACK, attacker);
        }

        int targetId = CommandParser.parseInt(cmd.arguments()[CommandArgumentIndexes.FIRST],
                ErrorMessages.PLAYER_ID_NOT_NUMBER);

        gameState.attack(attacker, targetId);

        return new CommandResult(CombatMessages.ATTACKED_PLAYER + targetId, attacker);
    }

    private CommandResult handleMap(Player player) {
        return new CommandResult(MapRenderer.render(gameState.getMap()), player);
    }

    private CommandResult handleBackpack(Player player) {
        return new CommandResult(player.renderBackpack(), player);
    }

    private CommandResult handleStats(Player player) {
        return new CommandResult(PlayerRenderer.render(player), player);
    }

    private CommandResult handleHere(Player player) {
        Set<Actor> actors = gameState.getActorsInCurrentCell(player);
        String view = ActorRenderer.renderActorsInCell(actors, player);
        return new CommandResult(view, player);
    }

    private CommandResult handleInspect(Command cmd, Player player) {
        if (cmd.arguments().length != CommandOperandCounts.INSPECT) {
            return new CommandResult(UsageMessages.INSPECT, player);
        }

        Set<Actor> actors = gameState.inspectInDirection(player, cmd.arguments()[CommandArgumentIndexes.FIRST]);

        if (actors.isEmpty()) {
            return new CommandResult(ErrorMessages.NOTHING_TO_INSPECT, player);
        }

        String rendered = ActorRenderer.renderActors(actors);
        return new CommandResult(rendered, player);
    }

    private CommandResult handleEquip(Command cmd, Player player) {
        if (cmd.arguments().length != CommandOperandCounts.EQUIP) {
            return new CommandResult(UsageMessages.EQUIP, player);
        }

        int index = CommandParser.parseInt(cmd.arguments()[CommandArgumentIndexes.FIRST],
                ErrorMessages.INDEX_NOT_NUMBER);

        Weapon weapon = gameState.equip(player, index);
        return new CommandResult(
                CombatMessages.EQUIPPED_WEAPON + weapon.getName(),
                player
        );
    }

    private CommandResult handleUse(Command cmd, Player player) {
        if (cmd.arguments().length != CommandOperandCounts.USE) {
            return new CommandResult(UsageMessages.USE, player);
        }

        int index = CommandParser.parseInt(cmd.arguments()[CommandArgumentIndexes.FIRST],
                ErrorMessages.ITEM_INDEX_NOT_NUMBER);

        Potion potion = gameState.usePotion(player, index);

        return new CommandResult(ItemMessages.DRANK_POTION + potion, player);
    }

    private CommandResult handlePending(Player player) {
        if (player.peekPendingItem().isEmpty()) {
            return new CommandResult(ErrorMessages.NO_PENDING_ITEM, player);
        }

        Item item = player.peekPendingItem().get();
        return new CommandResult(PendingItemMessages.PENDING_ITEM_PREFIX + item.getName(), player);
    }

    private CommandResult handleDiscard(Player player) {
        gameState.discardPendingItem(player);
        return new CommandResult(PendingItemMessages.DISCARDED, player);
    }

    private CommandResult handleReplace(Command cmd, Player player) {
        if (cmd.arguments().length != CommandOperandCounts.REPLACE) {
            return new CommandResult(UsageMessages.REPLACE, player);
        }

        int index = CommandParser.parseInt(cmd.arguments()[CommandArgumentIndexes.FIRST],
                ErrorMessages.INDEX_NOT_NUMBER);
        gameState.replacePendingItem(player, index);

        return new CommandResult(PendingItemMessages.ADDED_TO_BACKPACK, player);
    }

    private CommandResult handleTrade(Command cmd, Player player) {
        if (cmd.arguments().length != CommandOperandCounts.TRADE) {
            return new CommandResult(UsageMessages.TRADE, player);
        }

        int targetId = CommandParser.parseInt(cmd.arguments()[CommandArgumentIndexes.FIRST],
                ErrorMessages.PLAYER_ID_NOT_NUMBER);

        int itemIndex = CommandParser.parseInt(cmd.arguments()[CommandArgumentIndexes.SECOND],
                ErrorMessages.INDEX_NOT_NUMBER);

        Player target = gameState.getPlayerById(targetId);
        gameState.tradeItem(player, target, itemIndex);

        return new CommandResult(TradeMessages.TRADED_ITEM_TO_PLAYER + targetId, player);
    }

    private Player join(String[] args) {
        if (args.length != CommandOperandCounts.JOIN) {
            throw new IllegalArgumentException(UsageMessages.JOIN);
        }

        int id = CommandParser.parseInt(args[CommandArgumentIndexes.FIRST], UsageMessages.JOIN);
        validatePlayerId(id);

        Player player = new Player(id);
        gameState.addPlayer(player);
        return player;
    }

    private void validatePlayerId(int id) {
        if (id < GameConstants.MIN_PLAYER_ID || id > GameConstants.MAX_PLAYER_ID) {
            throw new IllegalArgumentException(
                    String.format(
                            ErrorMessages.PLAYER_ID_OUT_OF_RANGE,
                            GameConstants.MIN_PLAYER_ID,
                            GameConstants.MAX_PLAYER_ID
                    )
            );
        }
    }

    private CommandResult handleHelp(Player player) {
        String helpMessage = String.join(TextConstants.NEW_LINE,
                UsageMessages.JOIN,
                UsageMessages.MOVE,
                UsageMessages.ATTACK,
                UsageMessages.MAP,
                UsageMessages.HERE,
                UsageMessages.INSPECT,
                UsageMessages.BACKPACK,
                UsageMessages.STATS,
                UsageMessages.EQUIP,
                UsageMessages.USE,
                UsageMessages.PENDING,
                UsageMessages.DISCARD,
                UsageMessages.REPLACE,
                UsageMessages.TRADE,
                UsageMessages.RESPAWN,
                UsageMessages.HELP
        );

        return new CommandResult(helpMessage, player);
    }

    private CommandResult handleDeadPlayer(Command cmd, Player player) {
        if (player == null || !player.hasDeathInfo()) {
            return null;
        }

        if (cmd.command().equalsIgnoreCase(CommandNames.RESPAWN)) {
            return null;
        }

        String specificDeathMessage = switch (player.getLastDeathCause()) {
            case PLAYER -> SystemMessages.SLAIN_BY_PLAYER_PREFIX
                    + player.getLastKillerId()
                    + SystemMessages.MESSAGE_SUFFIX;
            case MINION -> SystemMessages.SLAIN_BY_MINION;
            case UNKNOWN -> TextConstants.EMPTY;
        };

        String message = specificDeathMessage.equals(TextConstants.EMPTY)
                ? SystemMessages.DEAD_PLAYER_NOTIFICATION
                : specificDeathMessage
                + TextConstants.NEW_LINE
                + SystemMessages.DEAD_PLAYER_NOTIFICATION;

        return new CommandResult(message, player);
    }

    private CommandResult handleRespawn(Player player) {
        gameState.respawn(player);
        return new CommandResult(SystemMessages.RESPAWNED, player);
    }

    private boolean isPendingItemCommand(String command) {
        return switch (command.toLowerCase()) {
            case CommandNames.REPLACE,
                 CommandNames.DISCARD,
                 CommandNames.BACKPACK,
                 CommandNames.STATS,
                 CommandNames.MAP,
                 CommandNames.PENDING -> true;
            default -> false;
        };
    }
}
