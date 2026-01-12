# MoneyOnMobKill

[![CurseForge](https://img.shields.io/badge/CurseForge-MoneyOnMobKill-orange?style=flat-square&logo=curseforge)](https://dev.bukkit.org/projects/moneyonmobkill)

An economy plugin that rewards players with money when they kill mobs. The plugin integrates with Vault to work with any economy provider and supports world-specific payment amounts, allowing different worlds to have different reward values.

## Overview

MoneyOnMobKill provides a simple way to add an economic incentive for hunting mobs. Every time a player kills a mob in a configured world, they receive a payment notification and the funds are deposited directly into their economy account. The plugin also includes a bonus feature that allows players to purchase experience points with their earned money.

This plugin requires Vault and a compatible economy plugin (like EssentialsX Economy, CMI, or iConomy) to function.

## Features

- **World-Specific Rewards** — Configure different payment amounts for different worlds. A mob kill in a survival world might pay differently than one in a farming world.
- **Vault Integration** — Works with any economy plugin that supports Vault, giving you flexibility in your server's economy setup.
- **Kill Notifications** — Players receive a message showing how much they earned and what mob type they killed.
- **Buy XP System** — Players can spend money to purchase experience points at configurable rates per world.
- **Silent Failure** — If something goes wrong (like the player not existing in the economy), the plugin handles it gracefully without spamming errors.

## Commands

- `/buyxp <amount>` — Purchases the specified amount of experience points. The cost is calculated based on the world-specific rate in the configuration. You must be in a world where XP purchasing is enabled.

## Configuration

The `config.yml` file contains two main sections:

### Money Worlds
```yaml
moneyworlds:
  world: 10.0
  survival: 15.0
  farm: 5.0
```
Each entry maps a world name to the amount of money paid per mob kill in that world. Worlds not listed will not pay out anything.

### XP Worlds
```yaml
xpworlds:
  world: 1.0
  survival: 0.5
```
Each entry maps a world name to the cost per experience point. For example, if set to `1.0`, buying 100 XP costs $100.

## How It Works

The plugin listens for entity death events and checks if the killer is a player. If so, it looks up the world name in the configuration. If the world has a configured payment amount, the plugin deposits that amount to the player's account using Vault and sends them a confirmation message.

For the XP purchase system, the plugin calculates the total cost by multiplying the requested XP amount by the world's rate, then attempts to withdraw that amount from the player's account. If successful, the XP is granted.

## Dependencies

- **Vault** — Required for economy integration. The plugin will disable itself if Vault is not installed.
- **Economy Plugin** — Any Vault-compatible economy plugin such as EssentialsX, CMI, iConomy, or others.

## Installation

1. Ensure Vault and an economy plugin are installed and configured.
2. Place the MoneyOnMobKill JAR in your `plugins` folder.
3. Start the server to generate the default configuration.
4. Edit `config.yml` to configure world payment amounts.
5. Reload or restart the server to apply changes.

## Permissions

The plugin does not define custom permissions. All functionality is available to all players by default, though you can use a permission plugin to restrict the `/buyxp` command if needed.

## Support

For issues or feature requests, visit the [Bukkit project page](https://dev.bukkit.org/projects/moneyonmobkill).
