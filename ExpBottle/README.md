# ExpBottle

ExpBottle is a utility plugin that allows players to convert their experience points into throwable experience bottles. This provides a way for players to store, trade, or transport their experience in item form. The conversion uses a configurable cost per bottle, making it a balanced way to bank experience.

## Features

- **Experience to Bottles**: Players can convert their accumulated experience points into physical experience bottles that can be stored in chests, traded with other players, or used later.

- **Batch Conversion**: Convert up to 64 experience bottles at once for convenience, limited by inventory space and available experience.

- **Inventory Handling**: Smart inventory management returns excess bottles if the player's inventory becomes full, refunding the corresponding experience.

- **Configurable Cost**: The experience cost per bottle can be configured (default is 10 XP per bottle).

## Commands

| Command | Description |
|---------|-------------|
| `/xpbottle <amount>` | Convert experience into the specified number of bottles |

## How It Works

When a player uses `/xpbottle`, the plugin:

1. Validates the requested amount (max 64)
2. Checks if the player has enough experience (amount × 10 XP)
3. Deducts the experience from the player
4. Creates the experience bottles and adds them to the player's inventory
5. If inventory is full, calculates how many bottles couldn't be given and refunds that experience

## Example Usage

```
/xpbottle 10
```
This would cost 100 experience points (10 bottles × 10 XP each) and give the player 10 experience bottles.

## Utility Class

The plugin includes a `Util` class with helper functions for:
- `getTotalExperience(Player)`: Calculate a player's total experience points including levels
- `setTotalExperience(Player, int)`: Set a player's total experience to a specific value

These utilities handle the complex Minecraft experience calculations that involve both level and progress.

## Configuration

Experience bottle cost and other settings are stored in YAML configuration files managed by the SettingsManager singleton.

## Dependencies

None - uses only the Bukkit/Spigot API.
