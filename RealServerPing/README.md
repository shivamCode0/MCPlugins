# RealServerPing

RealServerPing is a server list customization plugin that uses ProtocolLib to completely customize how your server appears in the Minecraft server list. It creates dynamic, colorful MOTDs with gradient text, custom player count displays, and version information that stands out from other servers.

## Features

- **Dynamic MOTD**: Displays a multi-line MOTD with animated-style gradient colors. The first line features rotating advertisements (advancements or enchantments), while the second line showcases server features.

- **Custom Version String**: Shows a styled version string with server branding in the ping response, visible when players hover over the connection icon.

- **Randomized Content**: Each ping has a chance to show different content variations, keeping the server list appearance fresh and engaging.

- **Player Recognition**: Can track pinging IP addresses to potentially show personalized welcome messages to known players (feature partially implemented).

- **Rich Text Formatting**: Uses hex color codes and formatting to create visually striking gradient text that stands out in server lists.

## Technical Implementation

The plugin intercepts `OUT_SERVER_INFO` packets using ProtocolLib and modifies the WrappedServerPing object before it's sent to the client. This allows complete customization of:
- MOTD (Message of the Day)
- Version name and protocol
- Player count display
- Player sample list

## Example Appearance

The server ping displays content like:
- **Line 1**: "1,000+ New Advancements" or "200+ New Enchantments" (with gradient colors)
- **Line 2**: "Custom Skills & Stats | 80+ Biomes & Revamped Nether"
- **Version**: "1.19 Update ✢ ShivamGames ✔"

## Random Color Palettes

The plugin uses two color palette sets for gradient generation:
- Palette 1: Lime, Orange, Pink, Purple, Blue
- Palette 2: Light Blue, Orange, Yellow, Green, Teal

## Dependencies

- **ProtocolLib**: Required for intercepting and modifying server ping packets
- **Adventure API**: For gradient text generation (optional, has fallback)

## Configuration

The plugin stores ping information in `pinginfo.yml` for tracking and potentially personalizing responses based on player history.

## Commands

| Command | Description |
|---------|-------------|
| (Various internal commands for testing) | Development/testing purposes |

## Note

This plugin is specifically designed for the ShivamGames server branding but can be adapted for other servers by modifying the text content and color schemes.
