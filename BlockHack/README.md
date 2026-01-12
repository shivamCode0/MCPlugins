# BlockHack

BlockHack is a creative movement plugin that spawns temporary glass blocks beneath players as they walk through the air. Unlike BlockDisappear which removes blocks, BlockHack adds them—allowing players to walk on invisible platforms that appear only for them. This is a client-side visual effect using block change packets.

## Features

- **Air Walking**: Glass blocks appear beneath your feet as you walk through the air, creating a temporary walkway only you can see.

- **Client-Side Rendering**: Uses `sendBlockChange()` to show glass blocks only to the player walking—other players see nothing.

- **Self-Cleaning**: Glass blocks automatically disappear 2 seconds after being created, keeping the visual clean.

- **Per-Player Toggle**: Each player can enable or disable the effect independently.

- **Admin Control**: Administrators can toggle the effect for other players.

## Commands

| Command | Description | Permission |
|---------|-------------|------------|
| `/blockhacktoggle` | Toggle for yourself | `shivam.blockhack` |
| `/blockhacktoggle <player>` | Toggle for another player | `shivam.blockhack` |

## How It Works

1. Player movement is tracked via PlayerMoveEvent
2. When a player with BlockHack enabled moves over air:
   - A glass block is rendered client-side below them
   - After 40 ticks (2 seconds), the glass is removed client-side
   - The actual world blocks are never modified

## Visual Effect

From the player's perspective:
- Glass blocks appear beneath their feet as they walk
- Blocks fade out after 2 seconds
- Creates an invisible bridge effect

From other players' perspectives:
- Nothing visible—they see the player walking on air

## Cleanup

The plugin handles cleanup for:
- **PlayerQuitEvent**: Removes players from the active list
- **PlayerKickEvent**: Removes players from the active list

## Technical Notes

Uses the deprecated `sendBlockChange(Location, Material, byte)` method for compatibility. The byte parameter (data value) is set to 0 for plain glass.

Since this is client-side only, other plugins' block protection won't interfere, and no actual world modifications occur.

## Use Cases

- Creative mode flight alternatives
- Special VIP/donor abilities
- Spectacle and visual effects
- Testing and development
- Unique server mechanics
