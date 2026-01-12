# TextInput

TextInput is a utility plugin that provides an anvil-based text input GUI system for collecting player input dynamically. It uses the AnvilGUI library to create custom input dialogs and supports command templating with placeholder substitution. This allows other systems to request text input from players and execute commands with their responses.

## Features

- **Anvil GUI Input**: Uses Minecraft's anvil interface as a text input dialog, providing a familiar interface for players to enter text.

- **Command Templating**: Define commands with placeholders that get replaced with the player's input, enabling dynamic command execution.

- **Enchanted Visual Feedback**: The input item displays with an enchantment glow (hidden enchant flag) for a polished appearance.

- **Command Delay**: Includes a `/commanddelay` command for executing commands after a specified tick delay.

## Commands

| Command | Description |
|---------|-------------|
| `/textinput <fieldname> <placeholder> <command>` | Open input GUI and execute command with input |
| `/commanddelay <ticks> <command>` | Execute a command after a delay |

## Example Usage

```
/textinput &aWarp\sID WARPID warp {{WARPID}}
```
This opens an anvil GUI titled "Enter Warp ID" and when the player enters text, it runs `/warp <their input>`.

```
/commanddelay 30 warp hub
```
This executes `/warp hub` after a 1.5 second delay (30 ticks).

## How It Works

1. Player runs `/textinput` with field name, placeholder, and command template
2. Plugin creates an anvil GUI with an enchanted paper item
3. Player types their input in the anvil's text field
4. On completion, the placeholder in the command is replaced with the input
5. The command is executed as the player

## Field Name Formatting

- Use `\s` for spaces in the field name (e.g., `Warp\sID` becomes "Warp ID")
- Use `&` color codes for colored field names

## Dependencies

- **AnvilGUI**: Required library for creating anvil-based input dialogs
- **Apache Commons Lang**: For string manipulation

## Technical Notes

The plugin uses `performCommand()` to execute commands as the player, meaning the player needs permission for whatever command is being run. The input is stripped of color codes before substitution to prevent color code injection.

## Use Cases

- Dynamic warp systems
- Custom search interfaces
- Player-to-player messaging systems
- Any situation requiring text input in a GUI
