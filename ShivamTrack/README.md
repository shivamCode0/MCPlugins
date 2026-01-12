# ShivamTrack

ShivamTrack (also known as CompassTrack) is a player tracking plugin that enables players to track other players using a compass. When tracking is enabled, the compass automatically points toward the tracked player's location, with distance displayed in the action bar. This is useful for PvP servers, minigames, or finding friends in large worlds.

## Features

- **Live Compass Tracking**: Your compass continuously updates to point toward the tracked player's location, updating every 5 ticks for smooth tracking.

- **Distance Display**: The action bar shows the tracked player's display name and current distance in blocks, keeping you informed of how close you are.

- **Special Compass Item**: When you start tracking, you receive an enchanted compass with a custom name identifying it as a tracker.

- **Automatic Cleanup**: When a tracked player logs off, all players tracking them are notified and tracking stops automatically.

## Commands

| Command | Description |
|---------|-------------|
| `/track <player>` | Start tracking the specified player |

## How It Works

1. Player runs `/track <playername>`
2. Plugin adds a tracking relationship (tracker → target)
3. An enchanted compass is given or the existing one is upgraded
4. Every 5 ticks, the compass target is updated and action bar is refreshed
5. When the target logs off, tracking relationships are cleaned up

## Action Bar Display

```
§aYou are tracking PlayerName §b(150 blocks away)§r§7 | §r§8 (/track)
```

## Tracking Compass

The tracking compass has:
- Custom name: "§r§bTracker §7 | §8 (/track)"
- Protection I enchantment (hidden)
- Glowing appearance

If you already have a compass in hand, it's converted to a tracker compass.

## Events Handled

- **PlayerQuitEvent**: Cleans up tracking when either tracker or target leaves
- **Scheduled Task**: Updates compass pointing every 5 ticks

## Technical Notes

The plugin uses a HashMap to store tracking relationships (tracker UUID → target UUID). The `getKeysByValue` helper method allows finding all players tracking a specific target for cleanup purposes.

Compass targets are set using `Player.setCompassTarget()`, which only affects that specific player's compass behavior.

## Use Cases

- Manhunt-style gamemodes
- Finding friends in large worlds
- PvP tracking systems
- Hide and seek games
