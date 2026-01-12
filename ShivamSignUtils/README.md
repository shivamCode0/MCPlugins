# ShivamSignUtils

ShivamSignUtils is a simple quality-of-life plugin that allows players with permission to use color codes on signs. When creating signs, players can use the `&` symbol followed by a color code to add formatted text to their signs, enabling more creative and informative signage.

## Features

- **Color Code Translation**: Automatically converts `&` color codes to proper formatting on sign text for authorized players.

- **Permission-Based**: Only operators or players with the specific permission can use color codes, preventing abuse.

- **All Lines Supported**: Color code translation applies to all four lines of the sign.

## Permissions

| Permission | Description |
|------------|-------------|
| `shivam.signcolors` | Allows using color codes on signs |
| Operator status | Automatically grants color code access |

## How to Use

When placing a sign, use `&` followed by a color/format code:
- `&a` - Green text
- `&b` - Aqua text
- `&c` - Red text
- `&l` - Bold
- `&o` - Italic
- `&n` - Underline

## Example

Typing on a sign:
```
&a&lWelcome!
&bTo the shop
&eItems inside
&7Click to enter
```

Results in:
- Line 1: Green bold "Welcome!"
- Line 2: Aqua "To the shop"
- Line 3: Yellow "Items inside"
- Line 4: Gray "Click to enter"

## Color Codes Reference

| Code | Color | Code | Format |
|------|-------|------|--------|
| &0 | Black | &l | Bold |
| &1 | Dark Blue | &m | Strikethrough |
| &2 | Dark Green | &n | Underline |
| &3 | Dark Aqua | &o | Italic |
| &4 | Dark Red | &r | Reset |
| &5 | Dark Purple | | |
| &6 | Gold | | |
| &7 | Gray | | |
| &8 | Dark Gray | | |
| &9 | Blue | | |
| &a | Green | | |
| &b | Aqua | | |
| &c | Red | | |
| &d | Light Purple | | |
| &e | Yellow | | |
| &f | White | | |

## Technical Notes

The plugin uses `ChatColor.translateAlternateColorCodes('&', text)` to convert the ampersand codes to proper section symbol codes that Minecraft recognizes.
