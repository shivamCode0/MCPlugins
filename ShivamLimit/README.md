# ShivamLimit

ShivamLimit is a security plugin that restricts access to command blocks for non-privileged players. It prevents players from placing, breaking, or interacting with any type of command block unless they have the bypass permission. This is essential for servers where command blocks are used for admin functions but shouldn't be accessible to regular players.

## Features

- **Block Placement Prevention**: Prevents players without permission from placing any type of command block, including:
  - Regular Command Blocks
  - Repeating Command Blocks
  - Chain Command Blocks
  - Legacy command block variants

- **Block Breaking Prevention**: Players cannot break existing command blocks without permission, protecting server infrastructure.

- **Interaction Prevention**: Clicking on a command block to view or modify its contents is blocked for unauthorized players.

## Protected Blocks

| Block Type | Material Name |
|------------|---------------|
| Command Block | `COMMAND_BLOCK` |
| Repeating Command Block | `REPEATING_COMMAND_BLOCK` |
| Chain Command Block | `CHAIN_COMMAND_BLOCK` |
| Legacy Command Block | `LEGACY_COMMAND` |
| Legacy Chain Command | `LEGACY_COMMAND_CHAIN` |
| Legacy Repeating Command | `LEGACY_COMMAND_REPEATING` |

## Permissions

| Permission | Description |
|------------|-------------|
| `shivamlimit.nolimit` | Bypass all command block restrictions |

## How It Works

The plugin listens to three events:
1. **BlockPlaceEvent**: Checks if the placed block is a command block type
2. **BlockBreakEvent**: Checks if the broken block is a command block type
3. **PlayerInteractEvent**: Checks if the clicked block is a command block type

If the player doesn't have the bypass permission and the block is a command block, the event is cancelled silently.

## Configuration

The plugin uses the default Bukkit configuration system. The configuration file is created with default values on first load.

## Use Cases

- Servers using command blocks for admin systems
- Protecting automated systems from tampering
- Minigame servers with command block-based mechanics
- Any server where command block access should be restricted

## Technical Notes

The plugin includes both modern and legacy material types for compatibility across different Minecraft versions. The `@SuppressWarnings("deprecation")` annotation acknowledges the use of legacy materials while maintaining backward compatibility.
