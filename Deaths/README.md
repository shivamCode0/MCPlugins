# Deaths

A death tracking and statistics plugin that records player deaths, categorizes them by cause, and provides PlaceholderAPI integration for displaying death statistics. Players can view their own death history or, with permission, check other players' death records.

## Overview

Deaths keeps a comprehensive log of how players die on your server. Each death is categorized by its cause (fall damage, entity attack, drowning, etc.) and stored persistently. The plugin integrates with PlaceholderAPI to make death statistics available in scoreboards, tab lists, and other placeholder-enabled plugins.

After dying, players receive a helpful message about the `/back` command with a short delay, giving them time to process what happened before offering assistance.

## Features

- **Death Cause Tracking** — Records every death with its specific cause (fall, lava, mob attack, PvP, etc.).
- **Per-Cause Statistics** — Tracks how many times a player has died from each cause individually.
- **Persistent Storage** — Death data is saved to YAML files and survives server restarts.
- **PlaceholderAPI Integration** — Exposes death statistics through placeholders for use in other plugins.
- **Permission-Based Viewing** — Players can view their own deaths; staff can view anyone's.
- **Death Location Hint** — After dying, players receive a message about returning to their death location.

## Commands

- `/deaths` — Shows your own death statistics, categorized by cause of death.
- `/deaths <player>` — Shows another player's death statistics. Requires the `deaths.others` permission.

## Permissions

- `deaths.others` — Allows viewing other players' death statistics. Without this permission, the `<player>` argument is ignored and players can only see their own deaths.

## Death Causes Tracked

The plugin tracks all Minecraft damage causes including:
- `fall` — Fall damage
- `lava` — Death by lava
- `fire` / `fire_tick` — Fire and burning damage
- `drowning` — Drowning in water
- `entity_attack` — Killed by mobs or players
- `entity_explosion` — Creeper explosions, etc.
- `void` — Falling into the void
- `starvation` — Hunger damage
- `poison` — Poison effects
- `wither` — Wither effect damage
- And all other Minecraft damage causes

## Configuration

### Data Storage
Player death data is stored in `playerdata.yml` under the `player-deaths` section, keyed by player UUID:

```yaml
player-deaths:
  550e8400-e29b-41d4-a716-446655440000:
    fall: 5
    entity_attack: 12
    void: 2
```

## PlaceholderAPI Integration

When PlaceholderAPI is installed, the plugin registers a custom expansion that provides death statistics. Placeholder formats are handled by the `SomeExpansion` class.

Example placeholders (format may vary):
- `%deaths_total%` — Total deaths
- `%deaths_<cause>%` — Deaths from a specific cause

## Technical Details

### Event Handling
The plugin listens for `PlayerDeathEvent` and extracts the last damage cause. It updates the player's death map in memory and immediately saves to disk, ensuring no data is lost.

### Delayed Message
After a death, the plugin schedules a task to run 5 seconds later (100 ticks) that sends the player a helpful message about the `/back` command. This delay gives players time to respawn and orient themselves.

### Logging
Each death is logged to the server console with the player name, cause of death, and exact location for administrative review.

## Files

- `Main.java` — Core plugin class with event handling and commands.
- `SettingsManager.java` — Configuration and data file management.
- `Util.java` — Utility methods for formatting and data retrieval.
- `DeathsAPI.java` — API methods for other plugins to access death data.
- `SomeExpansion.java` — PlaceholderAPI expansion registration.

## Installation

1. Place the Deaths JAR in your `plugins` folder.
2. Optionally install PlaceholderAPI for placeholder support.
3. Restart the server.
4. Deaths are automatically tracked from this point forward.

## Developer API

The `DeathsAPI` class provides methods for other plugins to access death statistics programmatically. Consult the source code for available methods.

## Notes

The plugin mentions a `/back` command in the death message, but this command is not provided by the Deaths plugin itself. You'll need a separate plugin (like EssentialsX) that provides the `/back` functionality, or remove this message from the code.
