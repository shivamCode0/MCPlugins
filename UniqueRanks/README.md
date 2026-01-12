# UniqueRanks

[![CurseForge](https://img.shields.io/badge/CurseForge-UniqueRanks-orange?style=flat-square&logo=curseforge)](https://dev.bukkit.org/projects/uniqueranks)

A lightweight yet powerful rank management plugin that allows server administrators to create custom ranks with colored prefixes that display in both chat and the player list. Unlike permission-based rank plugins, UniqueRanks focuses purely on the visual presentation of ranks, making it easy to set up and use without complex permission hierarchies.

## Overview

UniqueRanks provides a simple way to assign custom prefixes to players that persist across server restarts and sessions. When a player joins the server or sends a chat message, their rank prefix is automatically applied to their display name and tab list entry. The plugin intelligently handles various chat format configurations, ensuring compatibility with other chat plugins.

The rank data is stored in a YAML file, making it easy to back up and manually edit if needed. Each rank is defined by a simple name and a prefix string that supports Minecraft color codes using the `&` symbol.

## Commands

- `/uniqueranks` — Displays the help menu with all available commands and version information.
- `/createrank <rank> <prefix>` — Creates a new rank with the specified name and prefix. The rank name must be alphanumeric, and the prefix can include color codes using `&` (e.g., `&c[Admin] `).
- `/setrank <player> <rank>` — Assigns a rank to a player. The player must be online when running this command, and you must use their exact username.
- `/listranks` — Shows all currently defined ranks along with their prefixes, making it easy to see what ranks are available.
- `/setprefix <rank> <prefix>` — Changes the prefix for an existing rank without needing to delete and recreate it.
- `/deleterank <rank>` — Permanently removes a rank from the system. Players who had this rank will no longer display the prefix.
- `/rluniqueranks` — Reloads the configuration and data files from disk, allowing you to apply changes without restarting the server.

## How It Works

When a player joins the server, UniqueRanks checks if they have been assigned a rank and updates their tab list name accordingly. During chat events, the plugin intercepts the message format and injects the player's prefix before their name. The plugin is smart enough to detect different chat format patterns (including `%s`, `%1$s`, display names, and plain names) and applies the prefix appropriately.

The plugin uses asynchronous event handling for chat events to ensure it doesn't block the main server thread, maintaining good performance even on busy servers.

## Configuration

UniqueRanks stores its data in two files:
- `config.yml` — Contains plugin settings (reserved for future configuration options).
- `data.yml` — Stores all rank definitions and player-to-rank assignments.

## Permissions

Currently, all commands are available to operators by default. The plugin is designed for servers where administrators manage ranks directly.

## Installation

1. Download the plugin JAR file from the releases page or compile from source.
2. Place the JAR file in your server's `plugins` folder.
3. Start or restart your server to generate the default configuration files.
4. Use `/createrank` to create your first rank, then `/setrank` to assign it to players.

## Support

For issues, feature requests, or questions, visit the [Bukkit project page](https://dev.bukkit.org/projects/uniqueranks).
