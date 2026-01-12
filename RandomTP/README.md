# RandomTP

RandomTP is a teleportation plugin that provides random teleportation functionality for players. It safely teleports players to random locations within configured bounds, useful for survival servers where players want to find unexplored areas or spread out from spawn.

## Features

- **Random Location Teleportation**: Teleports players to a random location within the world, helping them find new areas to explore or build.

- **Safe Location Finding**: Ensures the destination is safe for players to land on, avoiding lava, water, or dangerous drops.

- **Configurable Bounds**: Set minimum and maximum ranges for random teleportation to control where players can end up.

- **Cooldown System**: Prevents spam by implementing cooldowns between random teleport uses.

## Commands

| Command | Description |
|---------|-------------|
| `/randomtp` or `/rtp` | Teleport to a random location |

## How It Works

1. Player initiates random teleportation
2. Plugin generates random X and Z coordinates within bounds
3. Searches for a safe Y coordinate (solid ground with air above)
4. Validates the location is safe (not in lava, void, etc.)
5. Teleports player to the safe location
6. Starts cooldown timer

## Safety Checks

The plugin verifies destination locations for:
- Solid ground block
- Sufficient air space above
- Not inside liquids
- Within world height limits

## Configuration

Settings are managed through YAML configuration files:
- Minimum and maximum distance from center
- Cooldown duration
- Safe block types
- World restrictions

## Use Cases

- Spreading players out on survival servers
- Finding new areas to explore
- Starting new bases in unexplored territory
- Adventure and exploration gameplay

## Dependencies

- **Vault** (optional): For potential cost integration
