# BetterExplosions

BetterExplosions is a visual enhancement plugin that makes explosions more dramatic and realistic by converting destroyed blocks into falling block entities. When an explosion occurs, affected blocks don't just disappear—they fly outward as physical objects before landing and vanishing.

## Features

- **Physics-Based Destruction**: Blocks affected by explosions become falling block entities with random velocities, creating a scattered debris effect.

- **Random Scatter Pattern**: Each block receives a randomized velocity in all directions, creating natural-looking explosion debris patterns.

- **TNT Exclusion**: TNT blocks are not converted to falling blocks, allowing chain reactions to work normally.

- **No Item Drops**: Falling blocks from explosions don't drop items when they land, preventing massive item spam.

- **Test Command**: Administrators can create explosions for testing with a simple command.

## Commands

| Command | Description |
|---------|-------------|
| `/createexplosion <power>` | Create an explosion at your location |

## How It Works

1. EntityExplodeEvent is intercepted at LOW priority
2. For each block in the explosion's block list:
   - Original block is replaced with air
   - A falling block entity is spawned at that location
   - Random velocity is applied (±0.75 blocks/tick in each axis)
   - The falling block is set not to drop items

## Visual Effect

When an explosion occurs, blocks:
- Launch outward in all directions
- Travel short distances before falling
- Land and disappear without dropping items
- Create a much more dynamic visual than standard explosions

## Technical Notes

The plugin uses the legacy `spawnFallingBlock(Location, Material, byte)` method for compatibility. The FallingBlock entities have:
- `setDropItem(false)` - No item drops on landing
- Random velocity in range [-0.75, 0.75] for X, Y, and Z

The LOW priority ensures the event runs early, allowing other plugins to cancel or modify if needed.

## Use Cases

- Enhancing TNT cannon battles
- Dramatic raid/siege events
- Cinematic server content
- Making survival more visually engaging
- PvP servers with explosive gameplay
