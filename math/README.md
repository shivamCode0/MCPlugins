# Math

Math is a standalone Java Swing desktop application designed as an educational math practice tool. Unlike the other projects in this repository which are Minecraft plugins, this is a pure Java application with a graphical user interface for practicing arithmetic operations. It generates random math problems and tracks the user's correct and incorrect answers.

## Features

- **Multiple Operation Types**: Supports addition, subtraction, and multiplication problems. Users can select which operation type they want to practice through a right-click context menu.

- **Customizable Difficulty**: Users can set the maximum numbers for both operands, allowing them to practice with larger or smaller number ranges. Default maximum is 99 for both numbers.

- **Progress Tracking**: Displays a progress bar and counter showing correct vs incorrect answers throughout the practice session.

- **Clean UI**: Uses the system look and feel for a native appearance, with a simple interface featuring large, readable fonts.

## How to Use

1. Right-click anywhere in the window to access the settings menu
2. Select the question type (Addition, Subtraction, or Multiplication)
3. Optionally adjust the maximum numbers for each operand
4. Click the arrow button to generate a new problem
5. Type your answer and submit
6. Track your progress with the built-in counter

## Technical Details

The application is built with:
- Java Swing for the GUI
- JFrame as the main window
- JPopupMenu for the right-click settings menu
- JProgressBar for visual progress tracking
- ButtonGroup for operation type selection

## Classes

| Class | Description |
|-------|-------------|
| `MathUI.java` | Main application window and UI logic |
| `M.java` | Utility class with random number generation |
| `Box.java` | Additional UI components |
| `Box2.java` | Additional UI components |

## Running the Application

This is a standard Java application. Compile and run the `MathUI` class:

```bash
javac math/*.java
java math.MathUI
```

## Note

This is not a Minecraft plugin - it's a standalone educational application that happens to be in the same repository as Minecraft server plugins.
