# 1.16ServerPlugin

1.16ServerPlugin is a server branding and customization plugin designed for Minecraft 1.16+ servers. It provides dynamic player list customization, boss bar displays, death message formatting with display names, command blocking, and integrates with SuperVanish to show accurate player counts while respecting vanished players.

## Features

- **Dynamic Player List**: Updates player tab list with custom header, footer, and names every second. Shows player display names in the list and includes online player count (excluding vanished players).

- **Server Branding Boss Bar**: A persistent blue boss bar displays the server address to all online players, providing consistent branding.

- **Custom Server List Ping**: Uses ProtocolLib to customize the server list appearance, showing accurate player count while hiding vanished players.

- **Death Message Formatting**: Replaces player names in death messages with their display names, supporting custom nicknames and prefixes.

- **Command Protection**: Blocks access to server information commands (/pl, /plugins, /ver, /version, /about) and prevents plugin:command syntax exploitation.

- **Fake /op Command**: Non-operators who try `/op <player>` receive a fake success message, providing humor and deterring exploitation attempts.

## Tab List Display

```
Header: §bYou are playing on §cmc.shivam.pro

Footer: §a>§b >§6 >§9 1.16 Survival Server§6 < §b<§a <
        §c-=-=-=-§2 mc.shivam.pro§c -=-=-=-
        §bPlayers Online: X
```

## Commands Blocked

For non-operators:
- `/pl`, `/plugins`
- `/ver`, `/version`
- `/about`
- `/bukkit:*` (any bukkit-namespaced command)
- Any `plugin:command` syntax

## Dependencies

- **ProtocolLib**: For server ping packet modification
- **SuperVanish/PremiumVanish**: For vanish-aware player counts

## Technical Implementation

The plugin uses:
- ProtocolLib packet listener for `OUT_SERVER_INFO` packets
- BukkitScheduler for periodic tab list updates
- EventHandler for death messages and command blocking
- VanishAPI for detecting invisible players

## Configuration

No configuration file—settings are hardcoded for the specific server setup. Modify the Main class to customize branding.

## Player Count Handling

Online player count displayed = `Bukkit.getOnlinePlayers().size() - VanishAPI.getInvisiblePlayers().size()`

This ensures vanished staff don't inflate the visible player count.

## Note

This plugin is configured specifically for the mc.shivam.pro server. To use on other servers, modify the hardcoded branding strings in the source code.
