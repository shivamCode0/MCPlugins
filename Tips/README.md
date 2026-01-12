# Tips

Tips is an automated messaging plugin that broadcasts helpful tips to players at regular intervals. It's designed to keep players informed about server features, rules, and commands through periodic announcements. The tips system includes cooldown management to prevent message spam.

## Features

- **Automated Tip Broadcasting**: Sends tips to players at configured intervals, keeping them informed about server features and commands.

- **Configurable Messages**: Tips are stored in configuration files, making it easy to customize the messages for your server.

- **Cooldown System**: Prevents tip spam by enforcing cooldowns between messages.

## Commands

The plugin includes commands for managing the tips system, though specific commands depend on configuration.

## Use Cases

- Informing new players about server features
- Advertising donation perks or ranks
- Sharing gameplay tips and tricks
- Promoting community events
- Reminding players of rules

## Configuration

Tips and timing settings are stored in YAML configuration files managed by the SettingsManager singleton. You can configure:
- The list of tips to broadcast
- Interval between tips
- Random vs sequential tip order
- Target audience (all players, new players only, etc.)

## Technical Notes

The plugin uses the standard SettingsManager pattern for configuration and a Util singleton for common operations. Tips are broadcast using Bukkit's messaging system.

## Example Tips

```yaml
tips:
  - "Use /spawn to return to the spawn point!"
  - "Join our Discord at discord.gg/example"
  - "Vote daily for rewards: /vote"
  - "Check out our shop at /shop"
  - "Need help? Ask staff or use /help"
```
