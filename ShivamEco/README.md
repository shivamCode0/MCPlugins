# ShivamEco

ShivamEco is a foundational economy framework plugin that provides text gradient utilities using the Adventure API. While the current implementation is minimal, it establishes the groundwork for custom economy features with beautiful text formatting. The plugin includes a settings manager for configuration persistence and utility classes for common operations.

## Features

- **Gradient Text Utility**: Includes a sophisticated gradient text function that smoothly interpolates between two colors across a string. This creates visually appealing text for economy-related messages and announcements.

- **Settings Management**: Uses a singleton SettingsManager pattern for handling player data configuration files, providing a consistent approach to data persistence.

- **Adventure API Integration**: Built with the modern Adventure API for text formatting, supporting TextColor, TextDecoration, and component-based message construction.

## Technical Details

The gradient function works by splitting the input string into individual characters, then calculating the interpolated color for each character based on its position. The `TextColor.lerp()` function handles the smooth color transition, and optional decorations can be applied to the entire result.

## Dependencies

- **Adventure API**: For modern text component formatting

## Project Structure

The plugin follows a standard structure with:
- `Main.java`: Plugin entry point with event registration
- `SettingsManager.java`: Singleton configuration handler
- `Util.java`: Utility functions

## Development Status

This plugin appears to be in early development. The command handler for `/votes` is empty, suggesting planned but not yet implemented functionality. The economy features referenced in the name have not been fully developed.

## Future Potential

Based on the naming and structure, this plugin could be expanded to include:
- Custom currency system
- Player balance management
- Economy transactions
- Formatted balance displays with gradient text
