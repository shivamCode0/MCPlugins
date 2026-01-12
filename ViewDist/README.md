# ViewDist

ViewDist is a simple utility plugin that allows players to customize their personal view distance independently of the server's default setting. Players can set their view distance to match their client settings or specify a custom value, giving them control over their visual experience and performance.

## Features

- **Custom View Distance**: Players can set their individual view distance to any value, allowing those with powerful computers to see farther or those with weaker systems to reduce load.

- **Client Sync**: Automatically match your server view distance to your client's view distance setting with a single command.

- **Permission-Based Access**: View distance modification is protected by permissions to control who can adjust their settings.

## Commands

| Command | Description | Permission |
|---------|-------------|------------|
| `/setviewdistance <distance>` | Set your view distance to a specific value | `viewdist.set` |
| `/updateviewdistance` | Sync view distance to match your client setting | `viewdist.set` |

## Example Usage

```
/setviewdistance 16
```
Sets your view distance to 16 chunks.

```
/updateviewdistance
```
Reads your client's view distance setting and applies it server-side.

## How It Works

The plugin uses Bukkit's `Player.setViewDistance()` method to set a per-player view distance. This overrides the server's default view distance for that specific player only, without affecting other players.

For the update command, it reads the client's view distance using `Player.getClientViewDistance()` and applies that value.

## Use Cases

- Allow players to increase view distance beyond server default
- Help players with performance issues by reducing their view distance
- Sync server view distance with client preferences
- Provide a quality-of-life feature for various hardware capabilities

## Permissions

| Permission | Description |
|------------|-------------|
| `viewdist.set` | Allows using view distance commands |

## Technical Notes

View distance changes take effect immediately but may cause a brief pause as new chunks are loaded or unloaded. Very high view distances can cause client-side lag regardless of server performance.

The maximum effective view distance is limited by the server's maximum view distance setting in `server.properties`.
