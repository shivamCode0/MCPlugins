# SeedPlantHelper

SeedPlantHelper is a farming automation plugin that automatically plants seeds in a spreading pattern when you plant a crop. It detects the type of farmland and crop you're planting, then recursively places the same crop on adjacent farmland blocks in a diagonal pattern. This dramatically speeds up large-scale farming operations.

## Features

- **Auto-Spreading Planting**: When you plant a crop, it automatically spreads diagonally to all connected farmland of the same type, planting crops as it goes.

- **Seed Consumption**: In survival mode, the plugin consumes seeds from your inventory for each additional crop planted. Creative mode players can plant freely without seed costs.

- **Multiple Crop Support**: Works with all major crops:
  - Wheat (uses Wheat Seeds)
  - Beetroot (uses Beetroot Seeds)
  - Carrots (uses Carrots)
  - Potatoes (uses Potatoes)
  - Nether Wart (uses Nether Wart)

- **Smart Ground Detection**: Only spreads to blocks with the same ground type as the original placement, preventing accidental planting on incompatible surfaces.

- **Toggle Per Player**: Each player can toggle the feature on or off based on their preference, with the setting persisting across sessions.

## Commands

| Command | Description |
|---------|-------------|
| `/toggleseed` | Toggle auto-planting on or off for yourself |

## How It Works

1. Player plants a crop on farmland
2. Plugin checks if the player has the feature enabled
3. Starting from the planted block, it recursively checks diagonal neighbors (±1 X, ±1 Z)
4. For each valid farmland block with air above it:
   - Consumes one seed/item from inventory (survival only)
   - Places the crop
   - Continues spreading from that block
5. Spreading happens with a small delay between waves for visual effect

## Technical Details

The spreading algorithm uses a diagonal pattern (corners only) rather than cardinal directions, which creates an interesting expanding diamond pattern. Each wave of spreading is delayed by 4 ticks (0.2 seconds) to prevent lag and create a visual planting animation.

## Configuration

Player toggle states are stored in a YAML data file as a list of UUIDs, ensuring preferences persist across server restarts.

## Dependencies

None - uses only the Bukkit/Spigot API.

## Use Cases

- Large farm preparation
- Quick replanting after harvest
- Setting up automated farm areas
- Speeding up early-game farming
