# LuckPermsCommandAddon

LuckPermsCommandAddon provides simplified shortcut commands for common LuckPerms operations. Instead of typing out the full LuckPerms command syntax, administrators can use shorter, more intuitive commands to manage player ranks.

## Features

- **Simplified Rank Commands**: Short commands that wrap LuckPerms' more verbose syntax.

- **Set Rank**: Quickly change a player's primary group with `/rankset`.

- **Add Rank**: Add an additional group to a player with `/rankadd`.

- **Remove Rank**: Remove a group from a player with `/rankremove`.

## Commands

| Command | LuckPerms Equivalent |
|---------|---------------------|
| `/rankset <player> <rank>` | `/lp user <player> parent set <rank>` |
| `/rankadd <player> <rank>` | `/lp user <player> parent add <rank>` |
| `/rankremove <player> <rank>` | `/lp user <player> parent remove <rank>` |

## Example Usage

```
/rankset notch vip
```
Sets notch's primary group to vip.

```
/rankadd notch builder
```
Adds the builder group to notch's groups.

```
/rankremove notch builder
```
Removes the builder group from notch.

## How It Works

Each command simply dispatches the corresponding LuckPerms command using `Bukkit.dispatchCommand()`. The sender's permissions are used for the dispatched command, so administrators need appropriate LuckPerms permissions.

## Requirements

- **LuckPerms**: Must be installed and configured
- LuckPerms command permissions for the user

## Commented Features

The source includes a commented-out `/ping` command that would show player latency using NMS. This was disabled, likely due to NMS compatibility concerns.

## Use Cases

- Simplifying common admin tasks
- Staff members who find LuckPerms syntax complex
- Quick rank management during events
- Reducing command typing for frequent operations
