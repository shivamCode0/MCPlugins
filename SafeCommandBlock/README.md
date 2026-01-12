# SafeCommandBlock

SafeCommandBlock is a security-focused plugin that provides granular control over command block access and usage on your Minecraft server. It intercepts command block packet communications using ProtocolLib to enforce permission-based restrictions, command whitelisting/blacklisting, and world-specific rules. This is essential for servers where you want to allow trusted players to use command blocks without giving them full operator access.

## Features

- **Permission-Based Access**: Only players with `SafeCommandBlock.access` permission can modify command blocks. This allows you to grant command block editing rights without requiring full operator status, improving server security.

- **Command Filtering**: Configure a whitelist or blacklist of commands that can be used in command blocks. This prevents abuse by restricting which commands players can execute through command blocks, even if they have access.

- **World Whitelisting**: Optionally restrict command block usage to specific worlds. Players cannot modify command blocks in non-whitelisted worlds, making it easy to control where automation is allowed.

- **Color Code Support**: Players with `SafeCommandBlock.color` permission can use color codes in command block commands using the `&` symbol, which are automatically translated to proper formatting codes.

- **Bypass Permission**: Players with `SafeCommandBlock.bypass` permission skip all filtering and restrictions, allowing administrators full access when needed.

## How It Works

The plugin uses ProtocolLib to intercept `CUSTOM_PAYLOAD` packets that contain command block data. When a player attempts to modify a command block, the packet is intercepted and validated against the configured rules before the change is applied. If the command is not allowed, the packet is cancelled and the player receives an error message.

## Commands

| Command | Description | Permission |
|---------|-------------|------------|
| `/resetcommand` | Clear the command in a command block you're looking at | `SafeCommandBlock.resetCommand` |
| `/setcommandname <name>` | Set the name of a command block | `SafeCommandBlock.setCommandName` |
| `/setcommand <command>` | Set the command in a command block | `SafeCommandBlock.access` |

## Permissions

| Permission | Description |
|------------|-------------|
| `SafeCommandBlock.access` | Allows access to modify command blocks |
| `SafeCommandBlock.bypass` | Bypasses all command filtering and restrictions |
| `SafeCommandBlock.color` | Allows using color codes in command blocks |
| `SafeCommandBlock.resetCommand` | Allows resetting command block commands |
| `SafeCommandBlock.setCommandName` | Allows setting command block names |

## Configuration

The plugin uses a configuration file to define:
- Whether to use whitelist or blacklist mode for command filtering
- The list of allowed/blocked commands
- Whether world whitelisting is enabled
- The list of whitelisted worlds

## Dependencies

- **ProtocolLib**: Required for intercepting command block packets

## Technical Notes

This plugin was originally decompiled and includes comments indicating CFR decompiler usage. The packet parsing logic extracts command information from the custom payload packet structure used by Minecraft for command block updates.
