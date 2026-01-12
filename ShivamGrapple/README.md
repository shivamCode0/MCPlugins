# ShivamGrapple

ShivamGrapple adds a grappling hook mechanic to Minecraft using modified fishing rods. Players can use specially crafted grappling hook items to launch themselves toward where their hook lands, creating exciting movement possibilities. The plugin features multiple power levels, cooldowns, and fall damage protection.

## Features

- **Grappling Hook Physics**: Hook to a surface and get launched toward it with calculated velocity based on distance and angle.

- **Multiple Power Levels**: Four power tiers (1-4) with increasing launch strength, allowing for longer distances and higher launches.

- **Fall Damage Protection**: Grapple users are protected from fall damage caused by grappling, making it safe to use.

- **Cooldown System**: A 2-second cooldown between grapple uses prevents spam and adds tactical timing.

- **Durability Consumption**: Grappling hooks consume durability (2 damage per use), requiring occasional repair or replacement.

## Power Levels

| Level | Horizontal Multiplier | Minimum Y Velocity | Maximum Y Velocity |
|-------|---------------------|-------------------|-------------------|
| 1 | 1.2x | 0.6 | 1.5 |
| 2 | 2.0x | 0.9 | 1.4 |
| 3 | 8.0x | 1.2 | 1.8 |
| 4 | 30.0x | 1.5 | 2.2 |

## Grappling Hook Item

A valid grappling hook must be a fishing rod with specific lore:
- Line 5 must contain "Grappling"
- Line 6 must contain "Power: X" where X is the power level (1-4)

## Commands

| Command | Description |
|---------|-------------|
| `/getgrapple <power>` | Get a grappling hook of the specified power level |

## Permissions

| Permission | Description |
|------------|-------------|
| `shivam.grapple.nocooldown` | Bypass the grappling hook cooldown |

## How It Works

1. Player casts the fishing rod (grappling hook)
2. When the hook lands, the plugin calculates a velocity vector toward that point
3. The vector is modified based on power level and clamped to safe values
4. Player is launched with the calculated velocity
5. Fall damage is disabled until landing
6. Cooldown begins

## Technical Notes

The velocity calculation uses `getVectorForPoints()` to compute the direction vector, which is then scaled based on power level. Y velocity has both minimum and maximum caps to ensure players always go upward and don't launch to extreme heights.

The falling damage protection uses a simple ArrayList to track players currently in a grapple state.

## Use Cases

- Parkour servers
- PvP mobility enhancement
- Exploration in large builds
- Fun movement mechanics for survival servers
