# SurvivalChallenge

SurvivalChallenge is a difficulty enhancement plugin that makes Minecraft survival mode significantly harder. It doubles damage taken by players, reduces damage dealt to common enemies, and limits saturation to create a more challenging survival experience. This is perfect for hardcore survival servers or players seeking extra difficulty.

## Features

- **Double Damage Received**: All damage taken by players is multiplied by 2, making combat much more dangerous and requiring more careful play.

- **Reduced Damage Output**: Damage dealt to common hostile mobs (Zombies, Spiders, Skeletons) is reduced to 1/3 of normal, making these enemies significantly tankier.

- **Saturation Limiter**: Player saturation is capped at 10 (half of maximum), meaning players will get hungry faster and need to manage food more carefully.

- **Gravity Enforcement**: Ensures players always have gravity enabled, preventing certain exploits or bugs.

## Affected Mechanics

| Mechanic | Normal | Challenge Mode |
|----------|--------|----------------|
| Damage Taken | 100% | 200% |
| Damage vs Zombies | 100% | 33% |
| Damage vs Spiders | 100% | 33% |
| Damage vs Skeletons | 100% | 33% |
| Max Saturation | 20 | 10 |

## Commands

| Command | Description |
|---------|-------------|
| `/survivalchallenge` | Toggle challenge mode (implementation varies) |

## How It Works

The plugin uses event listeners to modify game mechanics:
1. **EntityDamageEvent**: Doubles damage when the victim is a player
2. **EntityDamageByEntityEvent**: Reduces damage when a player attacks specific mob types
3. **Scheduled Task**: Runs every second to cap saturation and enforce gravity

## Use Cases

- Hardcore survival servers
- Challenge runs and speedrun variants
- Content creator challenge series
- Experienced players seeking more difficulty

## Technical Notes

The plugin includes commented-out experimental features like:
- Movement speed modification
- Health regeneration blocking
- Fall damage velocity adjustment

These were tested but disabled in the current version.

## Toggle System

The `enabled` boolean allows the challenge mode to be toggled on and off, though the toggle command implementation depends on configuration.
