# LHSMC1

LHSMC1 is an early version of the UniqueRanks plugin, providing a custom rank system independent of permission plugins. It allows server administrators to create, manage, and assign custom ranks with colored prefixes that display in chat and the player list. The plugin modifies chat formatting to include custom prefixes alongside player names.

## Features

- **Custom Rank Creation**: Create ranks with custom names and colored prefixes using the `/createrank` command. Rank names must be alphanumeric to ensure compatibility with configuration storage.

- **Chat Formatting**: Automatically modifies chat messages to include the player's custom rank prefix before their name. The plugin intelligently handles both display names and regular names in chat format strings.

- **Player List Integration**: Updates player list names on join and chat to reflect their custom rank prefix, ensuring consistent display across the server.

- **Rank Management**: Full suite of commands for managing ranks including creating, deleting, and modifying prefixes.

- **Color Code Support**: Use `&` color codes when creating prefixes, which are automatically translated to proper Minecraft formatting codes.

## Commands

| Command | Description |
|---------|-------------|
| `/uniqueranks` | Display help menu with all commands |
| `/uniqueranks list` | List all created ranks |
| `/uniqueranks reload` | Reload configuration and data files |
| `/createrank <rank> <prefix>` | Create a new rank with the specified prefix |
| `/deleterank <rank>` | Delete an existing rank |
| `/setrank <player> <rank>` | Assign a rank to a player |
| `/setprefix <rank> <prefix>` | Change a rank's prefix |
| `/listranks` | List all available ranks |
| `/rluniqueranks` | Reload plugin configuration |

## How It Works

When a player chats, the plugin intercepts the AsyncPlayerChatEvent and modifies the format string to include the player's rank prefix. It uses Apache Commons StringUtils for safe string replacement, handling multiple format string variations (%s, %1$s, display name, or regular name).

The player list name is updated on both join and chat events to ensure it stays synchronized with the player's rank prefix.

## Dependencies

- **Apache Commons Lang**: For string manipulation utilities

## Configuration

Player ranks and rank definitions are stored in YAML files managed by the SettingsManager singleton:
- Rank definitions with their prefixes
- Player-to-rank assignments

## Note

This is an early development version. The production version is the published UniqueRanks plugin available on CurseForge.
