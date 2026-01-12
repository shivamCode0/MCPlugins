# ProtocolTest

ProtocolTest is a demonstration plugin showcasing ProtocolLib's capabilities for modifying server ping responses. It randomizes player counts, adds custom player sample lines, and sets a dynamic MOTD that displays the current date. This is useful for learning ProtocolLib or creating unique server list appearances.

## Features

- **Randomized Player Count**: Both online and max player counts are randomized to extreme values (between -10 million and 10 million) for testing/demonstration purposes.

- **Custom Player Sample**: The hover player list shows three custom colored lines instead of actual player names.

- **Dynamic MOTD**: Displays the current date in the server's Message of the Day.

## Server List Appearance

**Player Count**: Shows random numbers like "5842371/−2948201"

**Player Sample (on hover)**:
```
Hello. This is line number one.
Hello. This is line number 2.
Hello. This is line number 3.
```

**MOTD**:
```
§bIt's currently §l01/15/2024
```

## Technical Implementation

The plugin:
1. Registers an async packet listener for `OUT_SERVER_INFO` packets
2. Intercepts the WrappedServerPing object
3. Modifies player counts, player list, and MOTD
4. Changes are sent to the client without affecting actual server state

## Code Example

```java
ping.setPlayersOnline(random.nextInt(-10000000, 10000000));
ping.setPlayersMaximum(random.nextInt(-10000000, 10000000));
ping.setPlayers(Arrays.asList(
    new WrappedGameProfile(UUID.randomUUID(), "§cHello. §rLine one."),
    // ...
));
ping.setMotD("§bIt's currently §l" + dateFormat.format(new Date()));
```

## Dependencies

- **ProtocolLib**: Required for packet interception

## Use Cases

- Learning ProtocolLib packet modification
- Testing server list customization concepts
- Creating unique/humorous server appearances
- Understanding WrappedServerPing structure

## Note

This is a test/demonstration plugin. The extreme random values for player counts would not be suitable for a production server and are used purely for testing purposes.
