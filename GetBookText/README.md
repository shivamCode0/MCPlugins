# GetBookText

GetBookText is a utility plugin that allows players to extract the raw text content from books they're holding. This is useful for reading book contents in chat, copying text for other uses, or debugging book-based systems.

## Features

- **Text Extraction**: Reads the text from a specific page of a held book and outputs it to chat with color codes stripped.

- **Written Book Support**: Works with both regular writable books (book and quill) and written books (signed books).

- **Clean Output**: Uses `ChatColor.stripColor()` to remove formatting codes, giving you the plain text content.

## Commands

| Command | Description |
|---------|-------------|
| `/getbooktext <page>` | Display the text content of the specified page |

## Example Usage

```
/getbooktext 1
```
Outputs the content of page 1 of the book you're holding.

## How It Works

1. Checks if the player is holding a writable or written book
2. Gets the BookMeta from the item
3. Retrieves the specified page number
4. Strips all color/formatting codes
5. Sends the plain text to the player

## Supported Books

| Material | Description |
|----------|-------------|
| `WRITABLE_BOOK` | Book and Quill (unsigned) |
| `WRITTEN_BOOK` | Signed/completed book |

## Error Handling

- Not holding a book: Error message
- Invalid page number: Exception caught and displayed
- Not a player: Error message

## Use Cases

- Copying book contents for external use
- Debugging book-based plugins
- Reading formatted text as plain text
- Extracting lore or story content

## Technical Notes

Page numbers in Minecraft's BookMeta are 1-indexed. The plugin uses `getPage(int)` which returns the raw page content including any formatting codes, which are then stripped for clean output.
