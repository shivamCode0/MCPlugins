# EmergencyAntiLag

EmergencyAntiLag is a performance protection plugin that automatically prevents catastrophic lag from explosion-based griefing or accidents. When the server's TPS drops below a critical threshold, the plugin automatically cancels explosions and removes primed TNT to prevent further performance degradation.

## Features

- **TPS Monitoring**: Continuously monitors the server's TPS (Ticks Per Second) using Minecraft's internal server metrics.

- **Automatic Explosion Prevention**: When TPS drops below 16, all explosions are automatically cancelled to prevent lag cascades.

- **TNT Cleanup**: When an explosion is blocked, all primed TNT entities across all worlds are removed to prevent queued explosions.

- **Block Clearing**: Explosion-affected blocks are converted to air even when the explosion is cancelled, preventing exploits where players could recover blocks from cancelled explosions.

- **Toggle Control**: Administrators can enable or disable the protection as needed.

## Commands

| Command | Description |
|---------|-------------|
| `/eal` | Toggle EmergencyAntiLag on or off |
| `/eal tps` | View the current server TPS |

## How It Works

1. The plugin uses NMS (net.minecraft.server) to access the server's `recentTps` array
2. On each EntityExplodeEvent, it checks if TPS is below 16
3. If TPS is critical:
   - Cancels the explosion event
   - Converts all affected blocks to air
   - Removes all PRIMED_TNT entities from every world
4. This prevents lag cascades where one explosion triggers more TNT

## TPS Thresholds

| TPS | Server State | Plugin Action |
|-----|-------------|---------------|
| 20 | Perfect | No action |
| 16-20 | Acceptable | No action |
| < 16 | Critical | Block explosions |

## Technical Notes

The plugin accesses the MinecraftServer directly via NMS to read the `recentTps` array. This is more accurate than calculating TPS manually and provides real-time performance data.

A background Lag runnable is scheduled to run every tick for additional monitoring (implementation in separate Lag class).

## Use Cases

- Protection against TNT cannon griefing
- Preventing lag machines from crashing the server
- Automatic recovery from accidental TNT chain reactions
- Server stability during large explosions

## Warning

This plugin uses NMS (net.minecraft.server) which is version-specific. The plugin may need updates when upgrading to new Minecraft versions.
