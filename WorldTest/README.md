# WorldTest

WorldTest is a simple world management plugin that allows administrators to create and load new Minecraft worlds on-the-fly. This is useful for testing world generation, creating temporary worlds, or dynamically expanding a server with new dimensions.

## Features

- **Dynamic World Creation**: Create new worlds at runtime without server restarts.

- **WorldCreator Integration**: Uses Bukkit's WorldCreator API for proper world initialization.

- **Automatic Registration**: Newly created worlds are added to the server's world list automatically.

## Commands

| Command | Description |
|---------|-------------|
| `/wtest <worldname>` | Create and load a world with the specified name |

## Example Usage

```
/wtest myworld
```
Creates a new world named "myworld" with default generation settings.

## How It Works

1. Receives the world name from the command
2. Creates a new WorldCreator with that name
3. Calls `Bukkit.createWorld()` to generate/load the world
4. Adds the world to the server's world list

## Technical Notes

- If the world already exists (folder present), it will be loaded rather than regenerated
- Uses default world generation settings (overworld, normal type)
- World is immediately available for teleportation after creation

## Error Handling

Any exceptions during world creation are:
- Printed to console with full stack trace
- Reported to the command sender with the exception message

## Potential Enhancements

The basic structure could be extended to support:
- World type selection (NORMAL, FLAT, AMPLIFIED, etc.)
- Custom generators
- Environment selection (NORMAL, NETHER, THE_END)
- Seed specification

## Use Cases

- Testing world generation
- Creating per-player or per-game worlds
- Dynamic dimension creation for minigames
- Server administration and world management
