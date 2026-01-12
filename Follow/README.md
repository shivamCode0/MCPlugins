# Follow

[![CurseForge](https://img.shields.io/badge/CurseForge-Follow-orange?style=flat-square&logo=curseforge)](https://dev.bukkit.org/projects/follow-spectate)

A spectating plugin that allows players to follow other players in first-person perspective while completely mirroring their inventory, health, hunger, and game mode. Unlike traditional spectator mode, Follow gives you the exact view the target player has, including their held items and hotbar selection.

## Overview

Follow is designed for server administrators and moderators who need to observe players without being detected, as well as for training scenarios where one player needs to see exactly what another player sees. When you follow someone, you become invisible to them (and they to you), you inherit their complete inventory state, and you teleport to their location every 0.75 seconds to maintain sync.

The plugin carefully preserves your original state—inventory, location, health, game mode—so when you stop following, everything is restored exactly as it was before.

## Features

- **Complete State Mirroring** — Your inventory is replaced with the target's inventory, including the currently selected hotbar slot. Your health and hunger bars match theirs exactly.
- **Invisible Following** — Both you and the target are hidden from each other, so the target won't know they're being watched.
- **Game Mode Sync** — Your game mode changes to match the target's, whether they're in survival, creative, or adventure mode.
- **Periodic Alerts** — Every minute, you receive a reminder that you're following someone with instructions on how to stop. Optionally, the target can also be notified.
- **State Restoration** — When you stop following, your original inventory, location, health, hunger, and game mode are all restored.
- **Automatic Cleanup** — If you disconnect or the server shuts down, the plugin attempts to restore your state properly.

## Commands

- `/follow <player>` — Starts following the specified player. You'll be teleported to their location and your state will mirror theirs until you stop.
- `/stopfollow` — Stops following and restores your original inventory, location, health, and game mode.

## How It Works

When you execute `/follow`, the plugin:
1. Saves your current inventory, location, health, max health, hunger, and game mode.
2. Hides you from the target player and the target from you.
3. Copies the target's complete inventory to you, including hotbar selection.
4. Starts a repeating task that teleports you to the target and syncs your stats every 0.75 seconds.

A separate task runs every minute to remind you that you're in follow mode and optionally alert the player being followed.

## Configuration

The `config.yml` file contains:
- `alert-players` — When set to `true` (default), the player being followed will receive notifications that someone is watching them. Set to `false` for fully silent observation.

## Permissions

The plugin uses Bukkit's default permission handling. All commands are available by default, but you can configure permissions through your permission management plugin.

## Installation

1. Download the plugin JAR and place it in your server's `plugins` folder.
2. Restart the server to generate the configuration file.
3. Optionally edit `config.yml` to disable player alerts.
4. Use `/follow <player>` to start following someone.

## Technical Notes

The plugin uses HashMaps to store player state, keyed by UUID for reliability. The sync task runs at 15-tick intervals (0.75 seconds) which provides smooth following without excessive server load. The alert task runs at 1200-tick intervals (1 minute).

## Support

For issues or feature requests, visit the [Bukkit project page](https://dev.bukkit.org/projects/follow-spectate).
