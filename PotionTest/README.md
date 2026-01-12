# PotionTest

PotionTest is a development and testing plugin that spawns lingering potion entities with configurable effects at all online players' locations. It's designed for testing potion mechanics, creating area-of-effect effects, or having fun with potion-based events.

## Features

- **Configurable Potion Effects**: Specify any potion effect type, duration, and amplifier via command arguments.

- **All-Player Targeting**: Potions spawn at every online player's location simultaneously.

- **Lingering Potions**: Uses lingering potion type for area-of-effect clouds that persist over time.

- **Zero Gravity**: Spawned potions have gravity disabled, creating the effect immediately at the spawn location.

## Commands

| Command | Description |
|---------|-------------|
| `/potiontest <type> [duration] [amplifier]` | Spawn potions at all player locations |

## Parameters

| Parameter | Default | Description |
|-----------|---------|-------------|
| type | (required) | Potion effect type name (SPEED, REGENERATION, etc.) |
| duration | 5 | Duration in seconds |
| amplifier | 0 | Effect power level (0 = level 1) |

## Example Usage

```
/potiontest REGENERATION 10 1
```
Spawns regeneration II potions lasting 10 seconds at all player locations.

```
/potiontest SPEED
```
Spawns speed I potions lasting 5 seconds (defaults) at all player locations.

## How It Works

1. Creates an ItemStack of SPLASH_POTION
2. Applies the specified potion effect via PotionMeta
3. Converts to LINGERING_POTION type
4. For each online player:
   - Spawns a SPLASH_POTION entity at their location
   - Sets the potion's item to the configured ItemStack
   - Disables gravity so it drops immediately

## Potion Effect Types

Common types include:
- SPEED, SLOW
- REGENERATION, POISON
- STRENGTH, WEAKNESS
- FIRE_RESISTANCE
- INVISIBILITY
- NIGHT_VISION
- JUMP (Jump Boost)

## Use Cases

- Testing potion effect mechanics
- Server events with mass effects
- Development and debugging
- Fun potion parties for players
