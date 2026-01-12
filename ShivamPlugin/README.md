# ShivamPlugin

A comprehensive utility library and server management plugin that provides shared functionality for multiple sibling plugins in this repository. It includes custom recipes, voting integration, scoreboard management, grappling hook mechanics, economy features, and a tip system.

## Overview

ShivamPlugin serves as both a standalone server plugin and a foundation library for other plugins. It was originally developed for a specific Minecraft server and includes many features tailored to that environment. The plugin integrates with several external plugins including Vault (economy), ProtocolLib (packets), PingAPI (server list), and SuperVanish (staff invisibility).

With 9 Java classes covering events, commands, recipes, and utilities, this is one of the more comprehensive plugins in the repository.

## Features

### Core Systems
- **Settings Manager** — Centralized configuration management for data persistence and configuration loading.
- **Economy Integration** — Full Vault integration for balance checks, deposits, and withdrawals.
- **Tab List Customization** — Custom header and footer for the player list showing server stats, player counts, TPS, ping, and balance.

### Gameplay Features
- **Grappling Hook** — A fully functional grappling hook system with physics-based movement.
- **Custom Recipes** — Adds custom crafting recipes to the server.
- **Tip System** — Rotating tips and announcements that display to players periodically.
- **Vote Tracking** — Integration with voting systems to track and reward player votes.
- **Scoreboard System** — Dynamic scoreboards showing player statistics.

### Server Management
- **Vanish Integration** — Works with SuperVanish to properly count online players and display vanish status.
- **PingAPI Integration** — Customizes the server list appearance with custom MOTD, player sample, and protocol name.
- **Always Sprint** — Configurable per-world feature that prevents hunger from dropping below sprint threshold.

## Structure

- `ShivamPlugin.java` — Main plugin class with initialization, scheduling, and core systems.
- `ShivamCommands.java` — Command handlers for player-facing commands.
- `ShivamEvents.java` — Event listeners for gameplay mechanics.
- `ShivamGrapple.java` — Grappling hook physics and mechanics.
- `ShivamScoreboard.java` — Dynamic scoreboard creation and updates.
- `ShivamRecipies.java` — Custom recipe registration.
- `ShivamVote.java` — Vote tracking and reward system.
- `Tip.java` — Tip message rotation and broadcasting.
- `SettingsManager.java` — Configuration and data file management.

## Configuration

The plugin uses a `config.yml` for settings and `data.yml` for persistent data storage. Key configuration options include:
- `announcementdelay` — How often (in ticks) to broadcast tips to players.
- `alwayssprint.<world>` — Enable always-sprint in specific worlds.

## Dependencies

### Required
- **Vault** — For economy integration. The plugin will disable itself if Vault is not found.

### Optional
- **ProtocolLib** — Enables additional packet-level features (currently disabled in code).
- **SuperVanish** — Integration for accurate online player counts that exclude vanished staff.
- **PingAPI** — Custom server list responses with dynamic player counts and MOTD.

## Technical Details

### Tab List Updates
The plugin runs a task that updates every player's tab list header and footer with dynamic information:
- Player count (excluding vanished players)
- Total registered players
- Current server TPS
- Individual player ping
- Player's economy balance
- Vote credits until next vote level

### Grappling Hook
The grappling hook system uses fishing rods as the trigger item. When a player hooks onto a surface, physics calculations launch them toward the hook point with appropriate velocity and arc.

### Tip System
Tips are loaded from a list and cycled through at configurable intervals. Each tip is broadcast to all online players using formatted messages.

## Installation

1. Install Vault and your preferred economy plugin.
2. Optionally install SuperVanish, PingAPI, and ProtocolLib for additional features.
3. Place the ShivamPlugin JAR in your `plugins` folder.
4. Restart the server to generate configuration files.
5. Configure the plugin as needed and restart again.

## Developer Notes

This plugin contains NMS code targeting version 1.8. If running on a different server version, some features may not work or may cause errors. The tab list header/footer functionality specifically requires NMS modifications for the targeted version.

Other plugins in this repository may depend on utilities provided by this plugin. Check import statements if you encounter dependency issues.

## Warning

This plugin was developed for a specific server environment and contains hardcoded values (like the server MOTD). You'll need to modify the source code if you want to customize these values for your own server.
