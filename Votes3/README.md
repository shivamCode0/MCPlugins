# Votes3

Votes3 is the third iteration of the voting plugin, maintaining all the features of Votes2 while serving as the production-ready version. It includes the complete tiered reward system with Vault economy integration, daily tracking, vote crate key rewards via ExcellentCrates, and vote reminders. This version represents the culmination of the Votes plugin series development.

## Features

- **Complete Reward System**: Full integration with Vault economy for token rewards and ExcellentCrates for vote crate keys. First daily vote gives both tokens and a crate key.

- **Tiered Daily Rewards**: Implements a decreasing reward scale throughout the day (10, 8, 7, 7, 5, 5, 5, then 3 tokens) to encourage early and consistent voting.

- **Smart Vote Reminders**: Players with more than 2 hours of playtime who haven't voted today receive a personalized reminder 4 minutes after joining.

- **UUID-Based Persistence**: Vote data is stored by UUID for online players, ensuring stats persist through username changes. Offline votes are stored by username until the player logs in.

- **Personalized Vote Links**: The `/vote` command generates a personalized URL that includes the player's username for easier tracking.

- **Anti-Spam Broadcasting**: Vote announcements have a 2-minute cooldown per player to prevent spam while still notifying the server of votes.

## Reward Structure

| Daily Vote | Token Reward | Crate Key |
|------------|-------------|-----------|
| 1st | 10 tokens | ✓ Vote Key |
| 2nd | 8 tokens | ✗ |
| 3rd | 7 tokens | ✗ |
| 4th | 7 tokens | ✗ |
| 5th | 5 tokens | ✗ |
| 6th | 5 tokens | ✗ |
| 7th | 5 tokens | ✗ |
| 8th+ | 3 tokens | ✗ |

## Commands

| Command | Description | Permission |
|---------|-------------|------------|
| `/vote` | Display voting page with personalized clickable link | - |
| `/votes` | View your voting statistics | - |
| `/votes <player>` | View another player's statistics | `votes.others` |

## Dependencies

- **Votifier/NuVotifier**: For receiving vote notifications from server list sites
- **Vault**: For economy integration and token rewards
- **ExcellentCrates**: For vote crate key distribution
- **Adventure API**: For modern text formatting with gradients and hover events

## Configuration

The plugin manages two configuration files:
- `playerdata.yml`: Persistent vote counts stored by UUID (online players) or username (offline voters)
- `daily.yml`: Daily vote tracking using date-stamped keys for reward tier calculation

## Technical Implementation

The plugin uses a ConcurrentHashMap for thread-safe vote cooldown tracking, with an asynchronous task that decrements cooldown timers every second. The Votifier event handler processes votes asynchronously to prevent main thread blocking during database operations.
