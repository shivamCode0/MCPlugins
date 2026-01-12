# Votes2

Votes2 is an enhanced version of the Votes plugin that adds economic rewards, daily vote tracking, and crate key integration. Building on the base vote tracking functionality, this version integrates with Vault for token rewards and ExcellentCrates for giving vote crate keys as bonuses. It also features a tiered reward system that encourages players to vote multiple times per day.

## Features

- **Tiered Token Rewards**: Players receive tokens for voting, with rewards decreasing throughout the day to encourage early voting. The first vote of the day gives 10 tokens, scaling down to 3 tokens for the 7th+ vote.

- **Vote Crate Keys**: First-time daily voters receive a bonus vote crate key via ExcellentCrates integration, providing additional incentive for daily voting.

- **Daily Vote Tracking**: Votes are tracked per day using a date-stamped system, allowing the plugin to reset bonuses daily and track voting patterns over time.

- **Vote Reminders**: Players who have been on the server for more than 2 hours and haven't voted today receive a friendly reminder 4 minutes after joining.

- **UUID-Based Storage**: Unlike the original Votes plugin, Votes2 stores vote data by player UUID for online players, ensuring data persists through name changes. Offline player votes are stored by username until they join.

- **Beautiful Announcements**: Vote broadcasts use Adventure API gradient colors with the player's display name, vote count, and reward information.

## Reward Tiers

| Vote # | Token Reward |
|--------|-------------|
| 1st | 10 tokens + Vote Crate Key |
| 2nd | 8 tokens |
| 3rd | 7 tokens |
| 4th | 7 tokens |
| 5th-7th | 5 tokens |
| 8th+ | 3 tokens |

## Commands

| Command | Description | Permission |
|---------|-------------|------------|
| `/vote` | Display voting links with personalized URL | - |
| `/votes` | View your own voting statistics | - |
| `/votes <player>` | View another player's voting statistics | `votes.others` |

## Dependencies

- **Votifier/NuVotifier**: Required for receiving vote notifications
- **Vault + Economy Plugin**: Required for token rewards
- **ExcellentCrates**: Required for vote crate key rewards (optional)
- **Adventure API**: For text formatting

## Configuration Files

- `playerdata.yml`: Stores permanent vote counts by UUID
- `daily.yml`: Tracks daily voting activity for tiered rewards

## Technical Notes

The plugin uses a ConcurrentHashMap for spam prevention cooldowns, which is decremented every second via an async task. This prevents vote announcement spam while still crediting the player and showing them their personal confirmation.
