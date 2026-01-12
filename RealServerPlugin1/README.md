# RealServerPlugin1

RealServerPlugin1 is a comprehensive server management plugin designed for feature-rich Minecraft servers. It combines multiple functionalities including custom menus, advancement announcements, item filtering, boss bar displays, and economy integration to create a polished player experience. The plugin uses ProtocolLib for packet manipulation and integrates with Vault for economy features.

## Features

- **Custom Server Menu**: Automatically gives players a server menu item on join that opens when right-clicked. The menu item appears in slot 9 and is protected from being moved or dropped. Players can toggle receiving the menu using configuration settings.

- **Advancement Announcements**: Custom formatted advancement announcements with beautiful gradient colors using the Adventure API. When multiple advancements are earned at once, they are batched together and shown in a hover tooltip to reduce chat spam.

- **Incendium Item Filter**: Uses ProtocolLib to filter item lore on-the-fly, specifically removing Incendium datapack patron item tags and replacing them with a note that special effects are disabled. This works on both individual slot updates and full inventory updates.

- **Boss Bar Display**: Rotating boss bar messages welcoming players to the server. The bar cycles through different messages and automatically adds all online players.

- **Player List Sync**: Keeps player tab list names synchronized with display names, ensuring custom nicknames appear properly in the tab list.

## Technical Details

The plugin includes an abstract `ClientItemFilter` class that provides a framework for intercepting and modifying items sent to clients via packets. The `IncendiumFilter` extends this to provide specific filtering for Incendium items. The packet listener hooks into both `SET_SLOT` and `WINDOW_ITEMS` packet types.

The advancement system uses the AdvancementInfo library to extract advancement titles and descriptions, then formats them using Adventure API components with gradient text colors and hover events.

## Dependencies

- **ProtocolLib**: Required for packet manipulation (item filtering, player info)
- **Vault**: Required for economy integration
- **Adventure API**: For modern text formatting with gradients and hover events
- **AdvancementInfo**: For parsing advancement data

## Commands

| Command | Description | Permission |
|---------|-------------|------------|
| `/getmenu` | Retrieve the server menu if lost | - |
| `/togglemenu` | Toggle automatic menu on join | - |

## Configuration

The plugin stores player menu preferences and other data in YAML configuration files managed by a custom SettingsManager.
