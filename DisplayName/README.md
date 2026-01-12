# DisplayName

[![CurseForge](https://img.shields.io/badge/CurseForge-DisplayName-orange?style=flat-square&logo=curseforge)](https://dev.bukkit.org/projects/displayname-nick-name)

A straightforward nickname plugin that allows players to set custom display names with full color code support. Display names persist across server restarts and are automatically synced to the player list (tab menu) for consistency throughout the server.

## Overview

DisplayName provides essential nickname functionality without the complexity of larger nickname plugins. Players can customize how their name appears in chat and the player list using Minecraft color codes. Administrators can also set nicknames for other players, making it useful for both self-service nickname systems and administrative name management.

The plugin periodically saves display names to a data file and updates the player list, ensuring nicknames remain consistent even if other plugins modify them temporarily.

## Features

- **Color Code Support** — Display names support the `&` color code format, allowing players to use colors, formatting, and styles in their nicknames.
- **Persistence** — Nicknames are stored in a YAML data file and automatically restored when players rejoin the server.
- **Tab List Sync** — The plugin updates player list names every 10 seconds to match display names, keeping everything synchronized.
- **Admin Controls** — Operators can set display names for other players using a separate command.
- **Reset Command** — Players can reset their display name back to their username at any time.
- **Tab Completion** — Previously used display names are suggested during tab completion for convenience.

## Commands

- `/displayname <name>` — Sets your own display name. Use `&` for color codes (e.g., `/displayname &b&lCoolName`).
- `/displaynameplayer <player> <name>` — Sets the display name for another player. Requires the `displayname.others` permission.
- `/resetname [player]` — Resets a display name back to the player's username. Without arguments, resets your own name. With a player argument, requires the `displayname.others` permission.
- `/displaynamehelp` — Shows basic help information and links.

## Permissions

- `displayname.use` — Allows access to the `/displayname` and `/resetname` commands for self-use. Required for basic functionality.
- `displayname.others` — Allows setting and resetting display names for other players using `/displaynameplayer` and `/resetname <player>`.

Operators bypass permission checks by default.

## How It Works

Display names are stored in the `data.yml` file under a `displayname` section, keyed by player UUID. When a player joins, the plugin checks if they have a saved display name and applies it. A repeating task runs every 10 seconds (200 ticks) to:
1. Update each player's tab list name to match their display name.
2. Save the current display names to disk.

This ensures that display names remain consistent even if other plugins or game mechanics temporarily change them.

## Configuration

The plugin generates two files:
- `config.yml` — Reserved for future configuration options.
- `data.yml` — Stores player display names, keyed by UUID for reliability.

## Installation

1. Place the plugin JAR in your server's `plugins` folder.
2. Start the server to generate configuration files.
3. Grant players the `displayname.use` permission to allow them to set their own nicknames.
4. Players can now use `/displayname <name>` to customize their appearance.

## Support

For issues or feature requests, visit the [Bukkit project page](https://dev.bukkit.org/projects/displayname-nick-name).
