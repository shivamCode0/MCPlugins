# ChatTest

ChatTest is a development plugin for testing gradient text in Minecraft chat. It provides a command that allows players to create messages with smooth color gradients between two specified hex colors. This is useful for creating visually appealing announcements, titles, or testing color schemes.

## Features

- **Gradient Text Generation**: Creates smooth color transitions between two hex colors across your message text.

- **HSV Color Interpolation**: Uses HSV (Hue, Saturation, Value) color space for interpolation, which produces more natural-looking gradients than RGB interpolation.

- **Hex Color Input**: Accepts standard hex color codes (with or without the # prefix) for both start and end colors.

## Commands

| Command | Description |
|---------|-------------|
| `/chatgradient <color1> <color2> <message>` | Send a message with gradient colors |

## Example Usage

```
/chatgradient #FF0000 #0000FF Hello World!
/chatgradient FF5500 00FF00 This is a gradient message
```

This would create text that smoothly transitions from red to blue (first example) or orange to green (second example).

## How It Works

1. Parses the two hex colors from the command arguments
2. Converts both colors from RGB to HSV color space
3. For each character in the message:
   - Calculates the interpolated HSV values based on character position
   - Converts back to RGB hex color
   - Applies the color code to that character
4. Sends the fully colored message through player chat

## Color Conversion

The Util class provides:
- `RGBtoHSV()`: Converts hex RGB to HSV float array
- `hsvToRgb()`: Converts HSV values back to hex RGB
- `convertFloatsToDoubles()`: Type conversion helper

## Technical Notes

The plugin uses Minecraft's extended hex color format (`§x§R§R§G§G§B§B`) introduced in 1.16+ for true color support. Each hex digit is prefixed with `§` to form the color code sequence.

## Dependencies

- **Apache Commons Lang**: For string joining utilities

## Use Cases

- Testing color schemes for server branding
- Creating colorful announcements
- Learning about color interpolation
- Developing gradient utilities for other plugins
