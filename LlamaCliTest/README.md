# LlamaCliTest

LlamaCliTest is a standalone Java command-line application for running local large language model (LLM) inference using the java-llama.cpp library. Unlike the other projects in this repository which are Minecraft plugins, this is a desktop application that provides an interactive chat interface with locally-running AI models.

## Features

- **Local LLM Inference**: Runs language models directly on your machine without requiring internet connectivity or API keys (after model download).

- **Automatic Model Download**: Downloads the specified model from Hugging Face on first run if not already present locally.

- **GPU Acceleration**: Configured to use 43 GPU layers for accelerated inference on compatible hardware.

- **Interactive Chat**: Provides a continuous conversation loop where you can chat with the AI model.

- **Configurable Generation**: Uses MiroStat V2 sampling with temperature 0.7 for quality text generation.

## Default Model

The application uses the Qwen2.5-0.5B-Instruct model by default:
- **Source**: Hugging Face (Qwen/Qwen2.5-0.5B-Instruct-GGUF)
- **Format**: GGUF (optimized for llama.cpp)
- **Size**: ~500MB

## How to Use

1. Run the application (JAR or compiled class)
2. Wait for model download on first run
3. Start chatting when you see the "User:" prompt
4. Type your messages and press Enter
5. The AI will respond as "Llama:"

## Example Conversation

```
User: Hello Llama
Llama: Hello. How may I help you today?
User: What is the capital of France?
Llama: The capital of France is Paris.
```

## Dependencies

- **java-llama.cpp**: Java bindings for llama.cpp inference
- **GGUF Model**: Downloaded automatically from Hugging Face

## Technical Details

| Setting | Value |
|---------|-------|
| Temperature | 0.7 |
| GPU Layers | 43 |
| Sampling | MiroStat V2 |
| Stop String | "User:" |

## Requirements

- Java 11+
- GPU with sufficient VRAM (optional but recommended)
- ~500MB disk space for model
- ~2GB RAM for inference

## Maven Build

This project uses Maven for dependency management. Build with:
```bash
mvn clean package
```

## Note

This is not a Minecraft plugin - it's a standalone CLI application for LLM experimentation that happens to be in the same repository.
