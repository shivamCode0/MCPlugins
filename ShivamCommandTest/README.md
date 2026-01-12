# ShivamCommandTest

ShivamCommandTest is a development and debugging plugin that provides a reflection-based command testing system. It allows operators to dynamically invoke methods on Player objects using commands, making it easy to test Bukkit API methods without writing code. This is invaluable for learning the API or debugging player behavior.

## Features

- **Dynamic Method Invocation**: Call any public method on a Player object using the `/testcmd` command. The plugin uses Java reflection to find and invoke the matching method.

- **Automatic Type Conversion**: Command arguments are automatically converted to appropriate types (integers, doubles, or strings) based on their format.

- **Method Discovery**: When a method signature doesn't match, the plugin displays valid method signatures for the specified method name, helping you find the correct parameters.

- **Method Help**: Use `/testcmdhelp` to explore available methods on the Player class.

## Commands

| Command | Description | Permission |
|---------|-------------|------------|
| `/testcmd <method> [args...]` | Invoke a method on yourself | OP only |
| `/testcmdhelp <method\|*>` | View method signatures | OP only |

## Examples

```
/testcmd setHealth 20
/testcmd setFoodLevel 20
/testcmd setGameMode SURVIVAL
/testcmd sendMessage Hello World
/testcmd setFlying true
```

## How It Works

1. The command parses arguments, automatically detecting numeric types
2. It constructs an array of argument types for reflection lookup
3. Uses `getClass().getMethod()` to find a matching method signature
4. Invokes the method with the provided arguments
5. If no match is found, it lists valid method signatures with that name

## Type Inference

Arguments are automatically converted:
- Numbers without decimals → `int`
- Numbers with decimals → `double`
- Everything else → `String`

## Error Handling

- **NoSuchMethodException**: Displays valid method signatures for the given method name
- **InvocationTargetException**: Shows the underlying exception message
- **SecurityException**: Logged and displayed to the player

## Use Cases

- Learning the Bukkit/Spigot API
- Testing player state changes
- Debugging player behavior
- Rapid prototyping without recompiling plugins

## Technical Notes

The Util class provides helper functions for:
- Converting argument lists to type arrays
- Formatting method signatures for display
- Printing available methods on the Player class
- Type array to string conversion

## Requirements

Requires OP status to use, as unrestricted method invocation can be dangerous.
