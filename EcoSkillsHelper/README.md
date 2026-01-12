# EcoSkillsHelper

A companion plugin for the EcoSkills skill system that provides administrative commands for managing player skill levels, viewing skill statistics, and recalculating skill data. This plugin extends EcoSkills with powerful management tools that aren't available in the base plugin.

## Overview

EcoSkillsHelper bridges the gap between EcoSkills' core functionality and the administrative needs of server operators. It provides commands to view detailed skill information for players, set specific skill levels, recalculate stats, and more. The plugin is built with a clean command architecture that makes it easy to extend with additional functionality.

The plugin requires EcoSkills to be installed and functioning properly.

## Features

- **View Player Skills** — See all skill levels and progress for any player in a nicely formatted display.
- **Set Skill Levels** — Administratively set a player's skill level to any value, with automatic XP calculation.
- **Recalculate Stats** — Force a recalculation of a player's skill-derived statistics.
- **Clean Command Architecture** — Built with an extensible command framework for easy customization.

## Commands

All commands are accessed through the `/eshelp` base command:

- `/eshelp skills <player>` — Displays all skill levels and XP progress for the specified player. Shows each skill's current level and progress toward the next level in a bracketed format like `[500/1000]`.

- `/eshelp setlevel <player> <skill> <level>` — Sets a player's skill to the specified level. The plugin calculates the correct XP amount needed for that level and applies it, ensuring consistency with EcoSkills' progression system.

- `/eshelp stats <player>` — Shows skill-derived statistics for a player.

- `/eshelp recalcstats <player>` — Forces a recalculation of a player's statistics based on their current skill levels. Useful if stats seem out of sync.

## Command Architecture

The plugin uses an abstract command pattern for clean organization:

```
CommandManager
├── AbstractCommand (base class)
├── SkillsCommand
├── SetLevelCommand
├── StatsCommand
└── RecalcStatsCommand
```

Each command class handles its own argument validation, tab completion, and execution logic. The `AbstractCommand` base class provides common functionality like usage messages and error handling through custom exceptions.

## How It Works

### Skills Display
The skills command iterates through all EcoSkills skill types and queries the API for each player's level and progress. It calculates the current XP and required XP for the next level, displaying them in an easy-to-read format.

### Level Setting
When setting a skill level, the plugin:
1. Calculates the total XP required to reach that level.
2. Resets the player's current progress in that skill to zero.
3. Grants the exact amount of XP needed for the target level.

This ensures the level is set correctly without any leftover or missing progress.

## Dependencies

- **EcoSkills** — The core skill plugin by Auxilor. EcoSkillsHelper is a companion that extends its functionality.
- **Bukkit/Spigot/Paper** — Standard server software.

## Installation

1. Ensure EcoSkills is installed and configured.
2. Place the EcoSkillsHelper JAR in your `plugins` folder.
3. Restart the server.
4. Use `/eshelp` to access the commands.

## Permissions

Commands are available to operators by default. You can configure permissions through your permission plugin if you need more granular access control.

## Tab Completion

The plugin provides intelligent tab completion:
- Player names are suggested from online players.
- Skill names are suggested from EcoSkills' registered skills.

## Developer Notes

The command framework is designed for extensibility. To add a new command:
1. Create a class extending `AbstractCommand`.
2. Implement the constructor with command name, description, and usage.
3. Override `run()` for execution logic and `tabComplete()` for suggestions.
4. Register the command in `CommandManager`.

The `Util` class provides helper methods for common operations like getting players, parsing integers, and null checking with descriptive error messages.
