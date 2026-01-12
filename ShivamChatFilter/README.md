# ShivamChatFilter

ShivamChatFilter is a simple chat moderation plugin that filters messages containing configurable blocked words. It scans player chat for banned phrases and cancels messages that contain them, notifying the player why their message was blocked.

## Features

- **Word Filtering**: Scans all chat messages for blocked words defined in the configuration file.

- **Space-Insensitive Matching**: Removes spaces before checking, preventing players from bypassing filters with "b a d w o r d".

- **Case-Insensitive**: Matching is case-insensitive, so "BadWord" matches "badword".

- **Player Notification**: Players are told exactly which word triggered the filter and reminded to keep the server friendly.

- **Console Logging**: Blocked messages are logged to console for moderation review.

- **Command Namespace Blocking**: Prevents players from using `plugin:command` syntax to bypass command permissions.

## Configuration

`config.yml`:
```yaml
blockedwords:
  - badword1
  - badword2
  - inappropriate
```

## How It Works

1. Player sends a chat message
2. Message has spaces removed and is converted to lowercase
3. Each blocked word is checked using `indexOf()`
4. If any blocked word is found:
   - Message is cancelled
   - Player receives notification with the matched word
   - Event is logged to console
5. Message is broadcast if no blocked words found

## Commands Blocked

The plugin also blocks command namespace exploitation:
- Any command containing `:` is cancelled for non-operators
- This prevents `bukkit:op` or `essentials:give` style bypasses

## Example Messages

**To Player**:
```
§cYour message was cancelled because it contained the text 'badword'.
§cPlease keep the server a friendly place to be.
```

**To Console**:
```
§cPlayerName's message was cancelled because it contained the text 'badword'.
```

## Limitations

- Uses substring matching, which may cause false positives
- No regex support for complex patterns
- No configurable punishment beyond message blocking
