# Votes

Votes is a vote tracking and reward plugin that integrates with Votifier to record and display player voting activity. When players vote on server listing websites, this plugin captures those votes, stores them persistently, and provides commands for players to view their voting statistics. The plugin features beautiful gradient text formatting using the Adventure API.

## Features

- **Vote Tracking**: Automatically captures votes from Votifier and stores them in a per-player YAML configuration. Votes are tracked by the voting service, allowing you to see which sites players use most frequently.

- **Vote Announcements**: When a player votes, a beautifully formatted announcement is broadcast to all online players using Adventure API gradient text. The announcement includes the player's name and the voting service they used.

- **Spam Prevention**: A cooldown system prevents vote announcement spam. If a player votes multiple times in quick succession, subsequent votes are only shown to that player rather than broadcast to the entire server.

- **Vote Statistics**: Players can view their voting history and statistics using the `/votes` command. Administrators can view other players' vote counts with the appropriate permission.

- **Vote Links**: The `/vote` command provides players with clickable links to the server's voting page, making it easy for them to find where to vote.

## Commands

| Command | Description | Permission |
|---------|-------------|------------|
| `/vote` | Display voting links with clickable URLs | - |
| `/votes` | View your own voting statistics | - |
| `/votes <player>` | View another player's voting statistics | `votes.others` |

## How It Works

The plugin listens for Votifier events and extracts the player's username and the voting service name. It then updates the player's vote count in the configuration file, with votes tracked separately by service. The vote map uses a special character replacement for periods in service names to ensure YAML compatibility.

## Dependencies

- **Votifier/NuVotifier**: Required for receiving vote notifications from server listing sites
- **Adventure API**: For modern text formatting with gradients and clickable links

## Configuration

Vote data is stored in `playerdata.yml` with each player's votes organized by voting service. The plugin uses a singleton SettingsManager pattern for configuration handling.

## Technical Notes

This is the base version of the Votes plugin. Later versions (Votes2 and Votes3) add additional features like Vault economy integration for vote rewards, daily tracking, and crate key rewards.
