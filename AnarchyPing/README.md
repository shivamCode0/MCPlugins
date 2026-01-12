# AnarchyPing

AnarchyPing is a server customization plugin designed for anarchy-style Minecraft servers. It modifies the server list ping response and restricts command access to prevent players from gathering information about the server's plugins and configuration. The minimal information approach fits the anarchy server aesthetic.

## Features

- **Custom Server List Appearance**: Modifies the server ping response to show:
  - Custom MOTD identifying it as an anarchy server
  - Maximum player count set to current players + 1 (always appears almost full)
  - Custom branding message

- **Command Hiding**: Removes all commands from tab-completion for non-operators, making it harder for players to discover available commands.

- **Plugin Information Protection**: Blocks access to sensitive commands like `/plugins`, `/version`, and `/about` for non-operators, preventing players from gathering information about the server's setup.

- **Namespace Blocking**: Prevents the use of `plugin:command` style commands (like `bukkit:version`) that could bypass command restrictions.

## Commands Blocked

For non-operators, the following commands are intercepted and blocked:
- `/pl`, `/plugins`
- `/ver`, `/version`
- `/about`
- Any command containing `:` (namespace prefix)

## Server List Appearance

```
§5§lUnbound57 §f- §c1.19 Anarchy
§fThis is a NEW server
```

The player count always shows as "almost full" by setting max to online + 1.

## Dependencies

- **ProtocolLib**: Required for modifying server ping packets

## Technical Implementation

The plugin uses ProtocolLib to intercept `OUT_SERVER_INFO` packets and modify the WrappedServerPing object. Command blocking is implemented through:
- `PlayerCommandSendEvent`: Clears the command list for non-ops
- `PlayerCommandPreprocessEvent`: Blocks specific commands before execution

## Use Cases

- Anarchy servers wanting to hide server information
- Servers preferring a mysterious or minimal information aesthetic
- Preventing command discovery by new players
- Creating a more challenging player experience

## Configuration

The MOTD and server name are currently hardcoded. To customize, modify the values in the Main class.
