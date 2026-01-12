# ShivamTest

A comprehensive testing sandbox designed for experimenting with advanced Minecraft server mechanics including packet manipulation, NMS (Net Minecraft Server) code, ProtocolLib wrappers, and low-level server functionality. This plugin serves as a development laboratory for features that may eventually be promoted to production plugins.

## Overview

ShivamTest is not a user-facing plugin—it's a developer's toolkit for understanding and testing complex Minecraft server internals. The plugin contains 19 Java classes spanning custom command frameworks, ProtocolLib packet wrappers, NMS utilities, and various experimental features.

The plugin is structured around a command management system that makes it easy to add and test new commands. It also includes ready-to-use packet wrapper classes for scoreboard manipulation, server info packets, and other protocol-level operations.

## Structure

### Core Classes
- `Main.java` — The plugin entry point that registers event listeners and sets up the command system.
- `CommandManager.java` — A flexible command management system that routes subcommands to their handlers.
- `ShivamMisc.java` / `ShivamMisc2.java` — Collections of miscellaneous event handlers and experimental features.
- `Util.java` — Utility methods used throughout the plugin.

### Command Framework
The plugin implements an abstract command pattern that makes adding new commands straightforward:
- `AbstractCommand.java` — Base class for all commands with built-in usage and error handling.
- `CooldownCommand.java` — Example command implementation demonstrating the pattern.
- `InvalidFieldException.java` / `UsageException.java` — Custom exceptions for command validation.

### ProtocolLib Wrappers
Ready-to-use packet wrapper classes for common operations:
- `AbstractPacket.java` — Base class for packet wrappers.
- `PacketWrapper.java` — Extended packet wrapper functionality.
- `WrapperPlayServerScoreboardDisplayObjective.java` — Manipulate scoreboard display.
- `WrapperPlayServerScoreboardObjective.java` — Create and manage scoreboard objectives.
- `WrapperPlayServerScoreboardScore.java` — Set and update scoreboard scores.
- `WrapperPlayServerScoreboardTeam.java` — Manage scoreboard teams.
- `WrapperStatusServerServerInfo.java` — Modify server list ping responses.
- `ChunkPacketProcessor.java` — Process and modify chunk data packets.

### NMS Utilities
- `TestNMS.java` — Direct NMS code for testing server internals.
- `NoFlashPacket.java` — Experimental packet for visual effects.

## Commands

The plugin registers a single command `/shivamtest` which serves as the entry point for all subcommands. The command manager routes to specific command classes based on the first argument.

## Use Cases

This plugin is useful when you need to:
- Test packet-level modifications before implementing them in a production plugin.
- Experiment with NMS code to understand how Minecraft servers work internally.
- Prototype new features quickly with the built-in command framework.
- Debug scoreboard issues by directly manipulating scoreboard packets.
- Learn how ProtocolLib packet wrappers are structured.

## Dependencies

- **ProtocolLib** — Required for packet manipulation features. The packet wrapper classes depend on ProtocolLib's infrastructure.

## Installation

1. Install ProtocolLib on your server.
2. Place the ShivamTest JAR in your `plugins` folder.
3. Restart the server.
4. Use `/shivamtest` to access available commands.

## Developer Notes

The command framework in this plugin uses a clean pattern where each command is a separate class extending `AbstractCommand`. This makes it easy to add new test commands:

1. Create a new class extending `AbstractCommand`.
2. Implement the `run()` method with your test logic.
3. Add the command to the `CommandManager`.

The packet wrappers follow ProtocolLib conventions and can be copied to other projects with minimal modification.

## Warning

This is a development/testing plugin and is not intended for production use. Some features may be incomplete, experimental, or cause unexpected behavior. Use on test servers only.
