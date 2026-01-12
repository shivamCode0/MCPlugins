# NovaChat

An advanced chat pipeline plugin that integrates sentiment analysis and AI classification capabilities into Minecraft server chat. NovaChat processes player messages to determine their emotional tone and can potentially route or filter messages based on AI analysis.

## Overview

NovaChat represents an experimental approach to chat management that goes beyond simple word filtering. By integrating sentiment analysis libraries and AI classification models, the plugin can understand the emotional context of messages—determining whether they're positive, negative, or neutral. This opens up possibilities for intelligent moderation, emotional analytics, and context-aware chat features.

The plugin currently implements VADER (Valence Aware Dictionary and sEntiment Reasoner) for sentiment analysis and has scaffolding for more advanced AI classification using machine learning models.

## Features

### Sentiment Analysis
The plugin uses VADER sentiment analysis to evaluate chat messages and determine their polarity:
- **Positive** — Messages with compound scores above 0.05.
- **Negative** — Messages with compound scores below -0.05.
- **Neutral** — Messages with compound scores between -0.05 and 0.05.

VADER is particularly well-suited for social media and chat contexts as it understands slang, emojis, and informal language.

### AI Classification (Experimental)
The `AIClassifier` class contains scaffolding for more advanced classification using:
- Hugging Face models for question vs. statement classification.
- ONNX runtime for efficient model inference.
- Async model loading to prevent server lag.

This feature is currently commented out but provides a foundation for future AI integration.

## Commands

- `/novachat` — Displays the plugin version and basic information.
- `/nquery <message>` — Analyzes a message and returns its sentiment classification. Useful for testing the sentiment analysis system.

## Technical Architecture

### Core Classes
- `Main.java` — Plugin entry point, command handling, and lifecycle management.
- `Events.java` — Chat event listeners for processing player messages.
- `SentimentService.java` — VADER sentiment analysis wrapper with clean result formatting.
- `AIClassifier.java` — (Experimental) Machine learning classification using Hugging Face/ONNX.
- `Settings.java` — Configuration file management.
- `Util.java` — Utility methods.

### Sentiment Service
The `SentimentService` class provides a simple interface for sentiment analysis:
```java
SentimentResult result = SentimentService.sentiment("I love this server!");
// result.label = "POSITIVE"
// result.score = 0.85
```

Results include both a label (POSITIVE/NEGATIVE/NEUTRAL) and a compound score for fine-grained analysis.

### AI Classifier (Future)
The AI classifier is designed to:
1. Load Hugging Face models asynchronously to prevent startup lag.
2. Use ONNX runtime for efficient inference.
3. Tokenize input text and run it through the classification model.
4. Return classification results (e.g., question vs. statement).

## Configuration

The plugin uses a settings system that manages multiple configuration files:
- `config.yml` — General plugin settings.
- `data.yml` — Persistent data storage.

## Dependencies

### Included
- **VADER Sentiment Analyzer** — Bundled library for sentiment analysis.

### Optional (for AI features)
- Deep Java Library (DJL)
- ONNX Runtime
- Hugging Face Tokenizers

## Use Cases

- **Moderation Assistance** — Flag or review messages with strong negative sentiment.
- **Analytics** — Track the emotional tone of server chat over time.
- **Adaptive Responses** — Trigger different responses based on message sentiment.
- **Question Detection** — Identify when players are asking questions (with AI classifier).

## Installation

1. Place the NovaChat JAR in your `plugins` folder.
2. Restart the server to generate configuration files.
3. Use `/nquery <message>` to test sentiment analysis.

## Developer Notes

The AI classification feature requires additional setup:
1. Download the appropriate model files.
2. Place them in the configured model directory.
3. Uncomment and configure the `AIClassifier` class.
4. Ensure ONNX runtime dependencies are available.

The plugin uses Maven for dependency management and includes a `dependency-reduced-pom.xml` from the shade plugin.

## Future Plans

- Complete AI classifier integration.
- Message routing based on sentiment.
- Webhook integration for external analysis.
- Staff alerts for concerning message patterns.
- Historical sentiment tracking and reporting.
