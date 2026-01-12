# ReloadPlugin

ReloadPlugin is a plugin management utility designed to allow server administrators to reload individual plugins without restarting the entire server. This is particularly useful during development or when making configuration changes that require a plugin restart.

## Features

- **Single Plugin Reload**: Reload a specific plugin by name without affecting other plugins or requiring a full server restart.

- **Permission-Based Access**: Only users with the `reloadplugin.user` permission can use the reload command, preventing unauthorized plugin manipulation.

## Commands

| Command | Description | Permission |
|---------|-------------|------------|
| `/reload <plugin>` | Reload a specific plugin | `reloadplugin.user` |

## Technical Details

The plugin includes a comprehensive `PluginUtil` class (originally from the PlugMan project) that provides robust plugin management functionality:

- **Enable/Disable Plugins**: Safely enable or disable plugins at runtime
- **Plugin Loading**: Load plugin JAR files dynamically
- **Plugin Unloading**: Properly unload plugins including closing class loaders and cleaning up registered commands
- **Command Map Access**: Uses reflection to access and modify Bukkit's internal command map

## PluginUtil Capabilities

The included PluginUtil class provides these operations:
- `enable(Plugin)`: Enable a disabled plugin
- `disable(Plugin)`: Disable an enabled plugin
- `enableAll()`: Enable all non-ignored plugins
- `disableAll()`: Disable all non-ignored plugins
- Plugin name matching and lookup utilities

## Warning

Reloading plugins at runtime can sometimes cause issues:
- Memory leaks from improperly unloaded classes
- Broken dependencies if reload order is wrong
- Listener registration issues
- Database connection problems

Use with caution in production environments. A full server restart is always the safest option.

## Dependencies

- **PlugMan**: Plugin management utilities (bundled as PluginUtil class)

## Development Status

The command handler currently checks permissions and validates arguments but the actual reload logic may need completion. The PluginUtil class provides all necessary functionality for implementing the reload feature.

## License

The PluginUtil class is from PlugMan and is licensed under the MIT License.
