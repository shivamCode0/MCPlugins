# ChatAIFixer

ChatAIFixer is a chat processing plugin that uses an external API to automatically fix and correct player messages before they're sent. It intercepts chat messages and sends them to a local OpenAI-based service for processing, which can fix spelling, grammar, and formatting issues in real-time.

## Features

- **Automatic Message Correction**: Player messages are automatically processed through an AI service that can fix typos, improve grammar, and clean up formatting before the message is broadcast.

- **Seamless Integration**: The correction happens transparently - players type normally and their messages are automatically improved without any special commands.

- **External API Processing**: Uses a local API endpoint (http://localhost:3000/api/openai_messagefixer) to process messages, allowing for customizable AI behavior.

## How It Works

1. Player sends a chat message
2. Plugin intercepts the AsyncPlayerChatEvent
3. Message is sent to the local AI API with context
4. API returns the corrected message
5. Original message is replaced with the corrected version
6. Message is broadcast to the server

## Configuration

The API key and endpoint are configured in the Util class:
- **API Endpoint**: `http://localhost:3000/api/openai_messagefixer`
- **API Key**: OpenAI API key for authentication

## Requirements

- A running local API server at port 3000 that proxies to OpenAI
- Valid OpenAI API key configured in the plugin
- Apache HttpClient library for HTTP requests

## Dependencies

- **Apache HttpClient**: For making HTTP requests to the AI service
- **OpenAI API**: External service for message processing (via local proxy)

## Technical Notes

The plugin uses synchronous HTTP calls in an async chat event, which is generally safe for chat processing. The Util class contains the core HTTP logic using Apache CloseableHttpClient and URIBuilder for constructing the API request with proper parameter encoding.

## Error Handling

If the API call fails or returns an error, the original message is sent with an error suffix appended. Players see an error message if something goes wrong with the API connection.

## Setup Requirements

1. Set up a local Node.js/Express server at port 3000
2. Create an endpoint at `/api/openai_messagefixer` that proxies to OpenAI
3. Configure a valid OpenAI API key
4. Start the API server before enabling the plugin
