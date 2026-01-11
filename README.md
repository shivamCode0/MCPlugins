# Shivam's Minecraft Plugins

This repository contains a collection of Minecraft server plugins developed for various gameplay features, administrative tools, and experimental mechanics. Each plugin is maintained as an independent project with its own source code and configuration.

Note: This repository serves as a monorepo for multiple plugins, so each plugin is located in its own folder. :)



## Plugins

### UniqueRanks
[![CurseForge](https://img.shields.io/badge/CurseForge-UniqueRanks-orange?style=flat-square&logo=curseforge)](https://dev.bukkit.org/projects/uniqueranks)

A rank customization plugin that provides distinct visual styles, prefixes, and display rules for different player ranks. This plugin goes beyond basic prefix management to offer comprehensive rank theming including colors, formatting, and special effects that make ranks feel meaningful and prestigious.

[View Documentation](UniqueRanks/README.md) • [Bukkit Page](https://dev.bukkit.org/projects/uniqueranks)

### Medic
[![CurseForge](https://img.shields.io/badge/CurseForge-Medic-orange?style=flat-square&logo=curseforge)](https://dev.bukkit.org/projects/medic-1)

Provides healing and support abilities with configurable cooldowns, consumable item hooks, and team-friendly effects. This plugin is designed for PvP or cooperative gameplay where dedicated support roles enhance the experience. It includes customizable healing amounts, range limits, and visual feedback.

[View Documentation](Medic/README.md) • [Bukkit Page](https://dev.bukkit.org/projects/medic-1)

### Follow
[![CurseForge](https://img.shields.io/badge/CurseForge-Follow-orange?style=flat-square&logo=curseforge)](https://dev.bukkit.org/projects/follow-spectate)

Implements player follow and escort mechanics that allow one player to automatically track another's movements. The plugin includes range checks, pathfinding nudges, and optional party integration. It's useful for tour guides, group navigation, or creating follow-the-leader mini-games.

[View Documentation](Follow/README.md) • [Bukkit Page](https://dev.bukkit.org/projects/follow-spectate)

### DisplayName
[![CurseForge](https://img.shields.io/badge/CurseForge-DisplayName-orange?style=flat-square&logo=curseforge)](https://dev.bukkit.org/projects/displayname-nick-name)

Manages player display names with support for color schemes, prefix synchronization, and session persistence. The plugin ensures that display names remain consistent across joins and can integrate with permission systems to provide rank-based formatting. It handles name conflicts and provides administrative tools for managing player identities.

[View Documentation](DisplayName/README.md) • [Bukkit Page](https://dev.bukkit.org/projects/displayname-nick-name)

### MoneyOnMobKill
[![CurseForge](https://img.shields.io/badge/CurseForge-MoneyOnMobKill-orange?style=flat-square&logo=curseforge)](https://dev.bukkit.org/projects/moneyonmobkill)

Awards configurable currency amounts when players kill mobs, with built-in anti-farming safeguards. The plugin tracks kill rates, applies diminishing returns if needed, and can differentiate payouts based on mob type or difficulty. It integrates with popular economy plugins to provide balanced monetary rewards.

[View Documentation](MoneyOnMobKill/README.md) • [Bukkit Page](https://dev.bukkit.org/projects/moneyonmobkill)

### Fly
[![CurseForge](https://img.shields.io/badge/CurseForge-CommandFly-orange?style=flat-square&logo=curseforge)](https://dev.bukkit.org/projects/fly-toggle-fly)

A flight management plugin with permission-aware checks, safety features, and convenience commands. It handles flight toggling, prevents fall damage when appropriate, and provides administrative controls for managing who can fly. The plugin integrates with permission systems and can apply flight restrictions based on world or region.

[View Documentation](Fly/README.md) • [Bukkit Page](https://dev.bukkit.org/projects/fly-toggle-fly)

### ShivamTest
A comprehensive testing sandbox with advanced packet manipulation and protocol-level testing capabilities. This plugin contains 19 Java classes including ProtocolLib wrappers for scoreboards, teams, and server info packets. It serves as a sophisticated testbed for experimenting with NMS code, packet handling, and low-level Minecraft mechanics before implementing them in production plugins.

[View Documentation](ShivamTest/README.md)

### EcoSkillsHelper
A well-architected plugin that provides integration hooks between economy systems and skill progression mechanics. With 10 Java classes organized into a command structure, this plugin wires currency-related events into experience-like progression flows. It allows servers to create economy-driven skill systems where players can spend money to improve abilities or earn currency through skill usage.

[View Documentation](EcoSkillsHelper/README.md)

### ShivamPlugin
A core utility library containing shared helpers and common functionality used across multiple sibling plugins. With 9 Java classes, this foundation plugin reduces code duplication by providing reusable components for configuration, database access, messaging, and other common tasks. Many other plugins in this repository depend on this as their base library.

[View Documentation](ShivamPlugin/README.md)

### RealServerPlugin1
A general-purpose utility plugin with 9 Java classes that serves as a grab-bag of server features and early-stage feature prototypes. This plugin often contains experimental mechanics that are being evaluated for promotion into dedicated plugins. It's a proving ground for ideas before they receive full development and refinement.

[View Documentation](RealServerPlugin1/README.md)

### NovaChat
An advanced chat pipeline plugin that handles filtering, formatting, routing, and potential integration with external services. With 6 Java classes and dependency management, this plugin represents a complete chat overhaul with support for multiple channels, AI integration, webhook forwarding, and sophisticated moderation tools. It's built to be highly extensible and configurable for complex server environments.

[View Documentation](NovaChat/README.md)

### Deaths
A comprehensive death tracking system with 5 Java classes that tracks and announces player deaths with detailed cause information and optional statistics. This plugin can log death events, calculate streaks, and provide rewards or penalties based on death patterns. It's useful for competitive servers that want to highlight player performance or create death-based challenges.

[View Documentation](Deaths/README.md)

### SafeCommandBlock
Implements comprehensive safeguards around command block usage with 5 Java classes covering validation, rate limiting, and optional audit logging. This plugin prevents command blocks from being exploited or causing performance issues while still allowing legitimate automation. It can restrict certain commands or monitor suspicious patterns to maintain server security.

[View Documentation](SafeCommandBlock/README.md)

### Votes
A voting rewards system with 4 Java classes that tracks player votes, manages streaks, and broadcasts appreciation messages. This plugin integrates with voting platforms to reward players who vote for the server. It includes configurable rewards, milestone bonuses, and streak tracking to encourage consistent voting behavior.

[View Documentation](Votes/README.md)

### Votes2
An alternative implementation of voting functionality with 5 Java classes used to test different reward logic approaches and command routing strategies. This plugin experiments with variations of the voting system to compare effectiveness and performance of different implementation approaches, helping refine the voting experience.

[View Documentation](Votes2/README.md)

### Votes3
A third experimental voting system with 5 Java classes exploring different storage backends and reward calculation strategies. This plugin continues the iteration on voting mechanics, testing new ideas for how to handle vote tracking, reward distribution, and player incentives across various server configurations.

[View Documentation](Votes3/README.md)

### ShivamEco
An experimental economy system plugin with 4 Java classes covering balance tracking, transaction logging, and potential shop integration hooks. This plugin serves as a testbed for economy mechanics and can either function standalone or provide integration points for other economy-dependent features throughout the server ecosystem.

[View Documentation](ShivamEco/README.md)

### math
A utility library with 4 Java classes containing mathematical helpers for vector operations, geometric calculations, and numeric routines. This plugin provides reusable math functions that other plugins can depend on, along with test harnesses for verifying calculation accuracy in gameplay mechanics.

[View Documentation](math/README.md)

### LHSMC1
A collection of local server utilities with 3 Java classes specifically configured for the LHS MC server environment. This plugin bundles common configuration defaults, helper commands, and custom mechanics that are tailored to that particular server's needs and player community.

[View Documentation](LHSMC1/README.md)

### PlayerSupport
A suite of utilities with 3 Java classes designed to assist players with help commands, guidance messages, and configurable support triggers. This plugin can automatically detect when players might need help and offer context-sensitive assistance. It's useful for onboarding new players or providing hints during gameplay.

[View Documentation](PlayerSupport/README.md)

### ExpBottle
A plugin with 3 Java classes that customizes experience bottle behavior including throw mechanics, experience amounts, and visual effects. This plugin allows fine control over how experience bottles work, making them more useful or balanced for specific server economies. It can modify particles, sounds, and the amount of experience granted per bottle.

[View Documentation](ExpBottle/README.md)

### ChatAIFixer
A plugin with 3 Java classes that attempts to automatically repair and improve player chat messages using AI language models. This plugin can correct typos, improve grammar, and optionally enforce style guidelines or safety rules. It's designed to be configurable so server administrators can choose how aggressively it modifies messages while maintaining the original intent of player communication.

[View Documentation](ChatAIFixer/README.md)

### ReloadPlugin
A plugin with 3 Java classes that provides controlled plugin reload capabilities designed to minimize downtime during development and testing. This plugin handles dependency management and proper shutdown/startup sequences to make reloading safer than standard server reload commands. It's particularly useful during iterative development cycles.

[View Documentation](ReloadPlugin/README.md)

### SeedPlantHelper
A farming automation plugin with 2 Java classes that streamlines agricultural workflows with automatic replanting and inventory-aware seed handling. This plugin detects when players harvest crops and can automatically replant seeds if available in inventory. It significantly improves the farming experience by reducing tedious repetitive actions.

[View Documentation](SeedPlantHelper/README.md)

### SetDurability
A plugin with 2 Java classes and comprehensive README documentation that allows modification of item durability values with support for enforcing caps and implementing custom decay rules. This plugin is useful for game balance, allowing administrators to make certain items more or less durable based on gameplay needs. It can prevent items from breaking completely or accelerate wear.

[View Documentation](SetDurability/README.md)

### RealServerPing
A diagnostic plugin with 2 Java classes that displays accurate ping measurements to real upstream servers, which is particularly helpful in proxy or network testing scenarios. Unlike client-reported ping, this plugin measures actual round-trip time to specific servers, providing valuable diagnostic information for network troubleshooting.

[View Documentation](RealServerPing/README.md)

### ShivamCommandTest
A sandbox environment with 2 Java classes specifically for prototyping and validating command implementations. This plugin tests command syntax parsing, tab completion functionality, permission checking, and argument handling. It's used to ensure commands work correctly before being integrated into production plugins.

[View Documentation](ShivamCommandTest/README.md)

### Tips
A plugin with 2 Java classes that displays rotating tips, hints, and message-of-the-day style content to players. This plugin helps onboard new players by surfacing helpful information periodically. Tips can be randomized, scheduled, or triggered by specific events to ensure players receive relevant guidance.

[View Documentation](Tips/README.md)

### RandomTP
A random teleportation plugin with 2 Java classes that provides random teleportation functionality with comprehensive safety checks for terrain hazards, region boundaries, and cooldown management. The plugin ensures players don't teleport into lava, void, or protected areas while maintaining fairness through configurable cooldown periods and distance limits.

[View Documentation](RandomTP/README.md)

### AnarchyPing
A lightweight ping display plugin with 2 Java classes specifically designed for anarchy-style servers where performance and minimalism are critical. Unlike traditional ping plugins, this one focuses on exposing real latency information to players without adding unnecessary overhead. It provides accurate network metrics while staying out of the way of other server operations.

[View Documentation](AnarchyPing/README.md)

### ChatTest
A dedicated testing environment with 2 Java classes for validating chat listeners, component formatting, and message handling. This plugin is used to verify hover actions, click events, legacy color code fallbacks, and other chat-related functionality. It's essential for ensuring chat features work correctly across different client versions and server configurations.

[View Documentation](ChatTest/README.md)

### EmergencyAntiLag
A reactive performance management plugin with 2 Java classes that monitors server TPS and automatically implements mitigation strategies when lag is detected. It can throttle expensive operations, clear entities, shed tasks, and alert staff members when performance degrades. This plugin acts as a safety net to prevent server crashes during unexpected load spikes.

[View Documentation](EmergencyAntiLag/README.md)

### ShivamLimit
A lightweight plugin that provides various gameplay limiters including usage caps, cooldown timers, and resource quotas. This plugin helps maintain game balance by preventing players from abusing certain mechanics or overwhelming the server. Limits can be configured per-player, per-group, or globally to ensure fair gameplay.

[View Documentation](ShivamLimit/README.md)

### TextInput
A simple utility plugin that provides utilities for parsing, validating, and responding to player text input. This plugin offers reusable components for handling player input in conversations, forms, or command arguments. It includes validation helpers and feedback mechanisms to improve the player input experience.

[View Documentation](TextInput/README.md)

### ViewDist
A single-class plugin that dynamically manages player view distance settings to balance performance and fairness. This plugin can adjust view distance based on server load, player location, or administrative policies. It helps maintain stable performance while giving players reasonable visibility ranges.

[View Documentation](ViewDist/README.md)

### ShivamSpawn
A straightforward spawn management plugin that manages spawn points with support for setting locations, safe teleportation, and first-join handling. This plugin ensures players always spawn in safe locations and can handle different spawn points for different groups or game modes. It includes teleportation safety checks to prevent spawning in hazards.

[View Documentation](ShivamSpawn/README.md)

### SurvivalChallenge
A minimalist plugin that adds configurable challenges and rulesets to survival mode gameplay. This plugin can introduce event-driven modifiers, difficulty scaling, or special conditions that make survival more interesting. It's designed to add variety and replayability to standard survival servers.

[View Documentation](SurvivalChallenge/README.md)

### ShivamTrack
A simple tracking plugin that tracks player locations, movements, or specific actions for auditing or mini-game purposes. This plugin can log where players go, detect when they enter certain areas, or monitor specific behaviors. The tracking data can be used for analytics, security, or gameplay mechanics.

[View Documentation](ShivamTrack/README.md)

### ShivamSignUtils
A utility plugin that provides advanced sign editing, formatting, and template tools for administrators and builders. This plugin goes beyond basic sign editing to offer bulk operations, color formatting, variable substitution, and reusable sign templates. It significantly improves productivity for builders creating signs.

[View Documentation](ShivamSignUtils/README.md)

### ShivamGrapple
A focused plugin that implements grappling hook mechanics complete with launch physics, fall damage negation, and cooldown management. This plugin adds mobility options through grappling hooks that players can use to traverse terrain quickly. It carefully balances physics realism with fun gameplay.

[View Documentation](ShivamGrapple/README.md)

### GetBookText
A single-purpose plugin that extracts and exports the text content from written books for logging, backup, or reuse purposes. This plugin is particularly valuable for mapmakers and administrators who need to preserve book content or migrate stories between servers. It supports both plain text and formatted output.

[View Documentation](GetBookText/README.md)

### LlamaCliTest
An experimental single-class plugin focused on llama entity interactions. This experimental plugin tests entity data manipulation, lead mechanics, movement AI, and other llama-specific behaviors. It serves as a sandbox for understanding how Minecraft handles certain entity types.

[View Documentation](LlamaCliTest/README.md)

### BetterExplosions
A simple plugin that completely overhauls explosion mechanics to make them more engaging and balanced. It adjusts explosion power calculations, modifies knockback physics, and customizes block drop behavior to ensure that explosions feel impactful without creating excessive griefing potential. The plugin allows fine-tuning of TNT, creeper, and other explosion sources independently.

[View Documentation](BetterExplosions/README.md)

### BlockDisappear
A minimalist plugin that creates temporary blocks that automatically remove themselves after configurable timers or triggered conditions. This plugin is particularly useful for parkour courses, mini-games, or puzzle maps where blocks need to appear and disappear dynamically. It handles block state management efficiently and provides options for particle effects and sound cues when blocks vanish.

[View Documentation](BlockDisappear/README.md)

### BlockHack
A simple sandbox plugin for experimenting with custom block interactions and protection systems. It provides hooks for special placement rules, custom break/place conditions, and event-driven effects that trigger based on block interactions. This plugin is often used as a testing ground for mechanics that will later be refined into production features.

[View Documentation](BlockHack/README.md)

### ChatFeatures
A lightweight chat enhancement plugin that consolidates common chat quality-of-life improvements including formatting presets, mention highlighting, channel routing, and lightweight filtering. This plugin consolidates common chat enhancements into a single package, making it easier to deploy a rich chat experience without installing multiple plugins. It supports custom formats, clickable elements, and hover tooltips.

[View Documentation](ChatFeatures/README.md)

### 1.16ServerPlugin
A foundational test plugin built specifically for Minecraft 1.16 servers. This plugin serves as a baseline scaffold for verifying plugin loading mechanisms, event registration systems, and basic command handling across different minor API versions. It's primarily used as a reference implementation when testing compatibility issues or developing new features that need to work across version boundaries.

[View Documentation](1.16ServerPlugin/README.md)

### Server2CMain
A basic single-class server control and monitoring toolkit likely developed for specific test environments. This plugin provides administrative commands and status displays tailored to particular server configurations or testing scenarios.

[View Documentation](Server2CMain/README.md)

### ShivamChatFilter
A simple chat filtering plugin with customizable word lists, severity levels, and bypass permissions. This plugin provides moderation tools to maintain appropriate chat environments while allowing administrators to fine-tune filtering aggressiveness. It supports multiple filter modes from warnings to automatic muting.

[View Documentation](ShivamChatFilter/README.md)

### ProtocolTest
A single-class diagnostic plugin that operates at the protocol level to probe packet structures, test version compatibility quirks, and explore edge cases in client-server communication. This plugin is essential for understanding low-level Minecraft networking and debugging issues that don't surface through normal API usage.

[View Documentation](ProtocolTest/README.md)

### LuckPermsCommandAddon
A simple addon plugin that adds convenience commands and shortcuts on top of the LuckPerms permission system. This plugin streamlines common administrative tasks like bulk permission changes, template application, and permission debugging. It's designed to complement LuckPerms without replacing any of its core functionality.

[View Documentation](LuckPermsCommandAddon/README.md)

### WorldTest
A minimal experimental plugin for testing world manipulation capabilities including generation tweaks and block change workflows. This plugin helps understand how Minecraft's world systems work and provides a testing ground for features that modify terrain, structures, or world generation rules.

[View Documentation](WorldTest/README.md)

### PotionTest
A simple experimental plugin for testing potion effect mechanics, custom durations, stacking rules, and visual feedback. This testing ground helps understand how Minecraft handles potion effects and allows experimentation with custom effect combinations that might be used in other plugins.

[View Documentation](PotionTest/README.md)

### aichat
An experimental plugin directory (currently minimal) intended to integrate AI capabilities into the chat system. This plugin was planned to explore various ways to process player messages through AI models, including message rewriting, content tagging, automatic moderation, and intelligent routing. The project is in early stages.

[View Documentation](aichat/README.md)

### Test23452345234
An ad-hoc testing module with a placeholder name, used for quick code experiments and throwaway prototypes. This plugin exists purely for temporary testing needs and may contain incomplete or experimental code that isn't intended for production use.

[View Documentation](Test23452345234/README.md)

### intellij-dummy
A placeholder module that exists solely to maintain IDE configuration consistency during development. This dummy project helps keep IntelliJ IDEA and other IDEs happy when syncing project structures or managing dependencies across the monorepo.

[View Documentation](intellij-dummy/README.md)

## Development Notes

Each plugin directory contains its own source code, configuration files, and should include a dedicated README with setup instructions, command documentation, permission nodes, and configuration examples. The link structure assumes each plugin will have a `README.md` file in its root directory.
