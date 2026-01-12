# aichat

The aichat folder appears to be a Maven project build output directory containing compiled classes and resources for an AI-related chat plugin. The actual source code is not present in this folder - only build artifacts exist in the `target/` directory.

## Project Structure

```
aichat/
└── target/
    ├── classes/
    ├── generated-sources/
    ├── maven-archiver/
    └── ...
```

## Status

This appears to be a compiled project without source files present in the repository. The plugin likely provides AI-powered chat functionality based on the naming convention, but without source code, specific features cannot be documented.

## Related Plugins

For AI-powered chat functionality, see:
- **NovaChat**: AI chat pipeline with sentiment analysis and conversation formatting
- **ChatAIFixer**: Uses OpenAI to fix message spelling/grammar
- **ChatFeatures**: AI-powered content moderation

## Build

This is a Maven project. If source files exist elsewhere, build with:
```bash
mvn clean package
```

## Note

If this is intended to be a complete plugin, the source files may need to be added to the repository.
