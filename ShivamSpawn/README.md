# ShivamSpawn

ShivamSpawn is a spawn management plugin that provides teleportation to a configurable spawn point, along with some fun utility commands. It includes spawn setting, spawn teleportation with a delay, firework launching, and a mass potion effect command for events.

## Features

- **Spawn Teleportation**: Players can teleport to the server's spawn point using `/spawn`. The teleport includes a 1-second delay for balance.

- **Spawn Configuration**: Operators can set the spawn location to their current position, which is saved to the configuration file for persistence.

- **World Support**: Spawn location includes the world name, allowing spawn points in different dimensions.

- **Firework Command**: Donors/ranked players can launch fireworks at their location for celebrations.

- **Mass Potion Effects**: Administrators can apply all potion effects to all online players for events or testing.

## Commands

| Command | Description | Permission |
|---------|-------------|------------|
| `/spawn` | Teleport to the server spawn | - |
| `/setspawn` | Set the spawn to your current location | OP only |
| `/firework` | Launch a firework at your location | `shivam.firework` |
| `/alleffects` | Give all potion effects to all players | `shivam.alle` |

## Spawn Teleportation

When a player uses `/spawn`:
1. They receive a message that they'll be teleported in 1 second
2. After 20 ticks (1 second), they're teleported to the saved spawn location
3. The spawn location is read from the configuration file
4. If no spawn is set, they're teleported to the world's default spawn

## Configuration

Spawn location is stored in `config.yml`:
```yaml
spawn:
  w: world_name
  x: 0.5
  y: 64.5
  z: 0.5
```

Note: Coordinates are stored with 0.5 offset to center players on blocks.

## Permissions

| Permission | Description |
|------------|-------------|
| `shivam.firework` | Allows using the firework command |
| `shivam.alle` | Allows applying all effects to all players |

## Technical Notes

- Spawn coordinates use the center of the block (adding 0.5) for clean positioning
- Firework launches use default firework meta with power 1
- The `/alleffects` command applies effects with duration 60 and amplifier 1
