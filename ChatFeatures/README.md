# ChatFeatures

ChatFeatures is a chat moderation plugin that integrates with an external AI classification service to detect and block unsafe or inappropriate messages before they're broadcast. It sends chat messages to a local HTTP API for content analysis and cancels messages that are flagged as unsafe.

## Features

- **AI-Powered Moderation**: Uses an external machine learning classifier to analyze chat messages for inappropriate content.

- **Real-Time Blocking**: Unsafe messages are cancelled before being broadcast, protecting the chat environment.

- **Detailed Logging**: When a message is blocked, the reason and full message are logged for administrator review.

- **User Feedback**: Players receive feedback when their message is blocked, including the reason why.

## How It Works

1. Player sends a chat message
2. Plugin sends the message to `http://localhost:42423/classify` via HTTP GET
3. The classifier returns a JSON response with:
   - `safe`: boolean indicating if the message is safe
   - `reason`: explanation if the message is unsafe
4. If unsafe, the message is cancelled and the player is notified

## API Integration

The plugin expects a local classifier service running on port 42423 with:

**Request**:
```
GET /classify?text=<message>
```

**Response**:
```json
{
  "safe": false,
  "reason": "Contains inappropriate language"
}
```

## Requirements

- Local classifier API running on port 42423
- HTTP client libraries (Apache HttpClient)
- JSON parsing library

## Dependencies

- **Apache HttpClient**: For making HTTP requests
- **org.json**: For parsing JSON responses

## Error Handling

If the classifier API is unavailable:
- An error message is sent to the player
- The error is printed to console
- The message handling continues (fails open)

## Logging

When a message is blocked:
```
[WARNING] User PlayerName sent unsafe chat message: reason
[INFO] "The blocked message content"
[INFO] {full JSON response}
```

## Setup Requirements

1. Deploy a text classification service on localhost:42423
2. Implement the `/classify` endpoint
3. Return JSON with `safe` boolean and `reason` string
4. Install the plugin and restart the server

## Use Cases

- Family-friendly servers
- Educational environments
- Large public servers
- Any server requiring proactive chat moderation
