# Fly (CommandFly)

[![CurseForge](https://img.shields.io/badge/CurseForge-CommandFly-orange?style=flat-square&logo=curseforge)](https://dev.bukkit.org/projects/fly-toggle-fly)

A simple and lightweight flight toggle plugin that allows players to enable or disable their ability to fly with a single command. Administrators can also toggle flight for other players, making it useful for both player convenience and administrative control.

## Overview

Fly provides the essential flight functionality that many servers need without any extra bloat. With one command, players can toggle their flight mode on or off. The plugin also supports targeting other players, so administrators can grant or revoke flight permissions on the fly (pun intended).

The plugin is intentionally minimal—it does one thing and does it well. There are no configuration files, no permissions (beyond what your permission plugin might add), and no complex features to manage.

## Commands

- `/fly` — Toggles your own flight ability. If flight is currently disabled, it will be enabled, and vice versa. You'll receive a message confirming your new flight status.
- `/fly <player>` — Toggles flight for another player. The specified player's flight status will be inverted, and you'll receive a confirmation message. This form of the command is available to operators.

## Usage Examples

```
/fly
→ "Your ability to fly is set to true"

/fly
→ "Your ability to fly is set to false"

/fly Steve
→ "Steve's ability to fly is set to true"
```

## How It Works

The plugin simply toggles the `allowFlight` property on the player object. When `allowFlight` is true, players can double-tap jump to start flying in survival or adventure mode (this is the same mechanism that creative mode uses). When toggled off, players immediately stop flying and fall normally.

The plugin handles error cases gracefully:
- Console users must specify a player (they can't fly themselves).
- If a player can't be found, a helpful error message is shown.
- Invalid command usage displays the correct syntax.

## Permissions

The plugin doesn't define its own permissions, relying on operator status for the ability to toggle other players' flight. You can add permission nodes through your permission plugin if you want more granular control:
- Use your permission plugin to create a custom permission for `/fly` access.
- Operator status is required to use `/fly <player>`.

## Installation

1. Download the plugin JAR and place it in your `plugins` folder.
2. Start or restart your server.
3. Players can immediately use `/fly` to toggle their flight.

No configuration is required.

## Technical Notes

The plugin broadcasts messages to all players when enabling and disabling, which serves as a simple logging mechanism. You may want to remove or customize this behavior if you prefer silent operation.

## Support

For issues or feature requests, visit the [Bukkit project page](https://dev.bukkit.org/projects/fly-toggle-fly).
