# Server2CMain

Server2CMain is a server branding plugin that provides player list customization, boss bar displays, death message formatting, and command protection. It's a streamlined version designed for a different server (cade.webiq.me) without the vanish integration of its sibling plugin.

## Features

- **Dynamic Player List**: Updates player tab list every second with:
  - Custom header showing server address
  - Custom footer with credits
  - Player display names in the list

- **Server Branding Boss Bar**: A persistent blue boss bar with 20-segment style displays the server address to all online players.

- **Death Message Formatting**: Replaces player names in death messages with their display names for nickname/prefix support.

- **Command Protection**: Blocks access to sensitive commands for non-operators:
  - `/pl`, `/plugins`
  - `/ver`, `/version`
  - `/about`
  - `/bukkit:*` commands
  - Any `plugin:command` syntax

- **Fake /op Response**: Non-operators who try `/op <player>` get a fake success message.

## Tab List Display

```
Header: §aYou are playing on §ecade.webiq.me
Footer: §bThis server was coded by Shivam.
```

## Boss Bar

A blue, 20-segment boss bar displays:
```
§aYou are playing on §ecade.webiq.me
```

## Commands Blocked

For non-operators:
- `/pl`, `/plugins`
- `/ver`, `/version`
- `/about`
- Any command with `:` (namespace prefix)

## Technical Implementation

The plugin uses:
- BukkitScheduler for periodic tab list and boss bar updates (every 20 ticks)
- PlayerDeathEvent for death message customization
- PlayerCommandPreprocessEvent for command blocking

## Differences from 1.16ServerPlugin

| Feature | 1.16ServerPlugin | Server2CMain |
|---------|------------------|--------------|
| Vanish Integration | Yes | No |
| ProtocolLib | Yes | No |
| Boss Bar Style | Basic | Segmented |
| Target Server | mc.shivam.pro | cade.webiq.me |

## Configuration

No configuration file—settings are hardcoded for the specific server setup.

## Resource Management

The boss bar is properly cleaned up on plugin disable to prevent orphaned boss bars from persisting.
