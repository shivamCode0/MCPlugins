# BlockDisappear

BlockDisappear is a special ability plugin that makes blocks disappear behind players as they walk. This creates a unique gameplay challenge where the ground literally vanishes beneath your feet after a short delay. The effect is toggleable per-player and can be applied to others by administrators.

## Features

- **Trailing Destruction**: Blocks directly below where you've walked are converted to air after a brief delay.

- **Delayed Effect**: Blocks don't disappear immediately—they vanish a few ticks after you leave, giving you time to keep moving.

- **Per-Player Toggle**: Each player can have the effect enabled or disabled independently.

- **Admin Control**: Administrators can enable/disable the effect for other players.

## Commands

| Command | Description | Permission |
|---------|-------------|------------|
| `/blockdisappeartoggle` | Toggle for yourself | `shivam.blockdisappear` |
| `/blockdisappeartoggle <player>` | Toggle for another player | `shivam.blockdisappear` |

## How It Works

1. Plugin tracks player movement via PlayerMoveEvent
2. When a player with BlockDisappear enabled moves:
   - The block below their previous position is noted
   - After 5 ticks (0.25 seconds), if the player has moved away:
   - That block is set to air

## Cleanup

The plugin handles cleanup for:
- **PlayerQuitEvent**: Removes players from the active list
- **PlayerKickEvent**: Removes players from the active list

## Use Cases

- Challenge maps and parkour
- Custom minigames
- Punishment for rule-breakers
- Creating temporary paths that disappear
- Tense survival challenges

## Technical Notes

The effect only triggers when the player has actually moved away from the block location. This prevents blocks from disappearing while you're standing still on them.

The 5-tick delay provides enough time for normal walking speed but not enough to stop and look around—keep moving or fall!

## Warning

This can be very destructive! Blocks are permanently removed (not restored), so use with caution on survival servers or areas with important builds.
