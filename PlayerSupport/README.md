# PlayerSupport

PlayerSupport is a player assistance plugin that provides customizable multipliers affecting damage taken, hunger depletion, and experience gain. Server administrators can adjust these multipliers per-player, making the game easier or harder for specific individuals. This is useful for helping new players get started, creating challenge modes, or providing temporary boosts.

## Features

- **Damage Reduction**: Players with a multiplier greater than 1 take reduced damage. All incoming damage is divided by the player's multiplier value, making them more survivable.

- **Hunger Slowdown**: Hunger depletion is reduced based on the multiplier. When a player's food level would decrease, there's a chance the event is cancelled based on their multiplier, making food last longer.

- **Experience Boost**: Experience orbs collected are multiplied by the player's multiplier value, allowing them to level up faster.

- **Per-Player Configuration**: Each player can have their own multiplier value, stored persistently in configuration files.

## Commands

| Command | Description |
|---------|-------------|
| `/setmultiplier <player> <value>` | Set a player's support multiplier |
| `/getmultiplier <player>` | View a player's current multiplier |

## Multiplier Effects

| Multiplier | Damage Taken | Hunger Rate | XP Gain |
|------------|-------------|-------------|---------|
| 1.0 (default) | 100% | 100% | 100% |
| 2.0 | 50% | 50% | 200% |
| 3.0 | 33% | 33% | 300% |
| 0.5 | 200% | 200% | 50% |

## How It Works

The plugin listens to three events:

1. **EntityDamageEvent**: Divides all damage dealt to players by their multiplier
2. **FoodLevelChangeEvent**: Uses probability to cancel hunger decrease events based on multiplier
3. **PlayerExpChangeEvent**: Multiplies experience amount by the player's multiplier

## Use Cases

- **New Player Assistance**: Set a multiplier of 2 or 3 for new players to help them survive their first days
- **Challenge Mode**: Set a multiplier below 1 for experienced players seeking extra difficulty
- **Event Rewards**: Temporarily boost multipliers as rewards for event participation
- **Balancing**: Adjust multipliers to balance gameplay for players with different skill levels

## Configuration

Player multipliers are stored in YAML configuration files managed by the SettingsManager singleton, persisting across server restarts.
