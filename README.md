# Drawing on a Complex Background

Java Swing application that demonstrates drawing an ellipse on a complex background with double buffering and mouse event handling.

## Task Description

Create a complex background consisting of multiple lines spaced 2 pixels apart. Draw an ellipse over the complex background at the mouse position. Handle mouse events and use double buffering when drawing.

## Features

- **Complex Background**: Bright neon-colored grid pattern with vertical and horizontal lines spaced 2 pixels apart
  - Vertical lines: Blue and cyan colors alternating
  - Horizontal lines: Pink and purple colors alternating
  - Semi-transparent gradient overlay for additional visual complexity

- **Interactive Ellipse**: 
  - Follows mouse cursor position in real-time
  - Semi-transparent fill (cyan color) allowing background to show through
  - Bright yellow outline for clear visibility
  - Soft shadow effect
  - Disappears when mouse leaves the window

- **Double Buffering**: Manual double buffering implementation using `BufferedImage` to prevent flickering and ensure smooth rendering

## Technical Implementation

- **Language**: Java 25
- **Framework**: Swing (javax.swing)
- **Graphics**: Java 2D API with antialiasing
- **Event Handling**: MouseMotionListener and MouseListener interfaces
- **Rendering**: Custom double buffering with BufferedImage

## How to Run

### Prerequisites
- Java 25 or higher installed
- JDK configured in system PATH

### Compilation and Execution

```powershell
# Compile
javac src/Main.java

# Run
java -cp src Main
```

Or if using an IDE (IntelliJ IDEA, Eclipse, etc.), simply run the `Main` class.

## Usage

1. Launch the application
2. Move your mouse over the window
3. Observe the ellipse following your cursor position
4. The ellipse will disappear when the mouse exits the window area

## Code Structure

```
Main.java
├── Main (JFrame)
│   └── Constructor: Sets up the main window
│   └── main(): Entry point using SwingUtilities
│
└── DrawPanel (JPanel)
    ├── Fields:
    │   ├── ELLIPSE_WIDTH, ELLIPSE_HEIGHT: Ellipse dimensions
    │   ├── mouseX, mouseY: Current mouse position
    │   └── backBuffer: BufferedImage for double buffering
    │
    ├── paintComponent(): Main rendering method
    ├── drawComplexBackground(): Renders the line pattern
    ├── drawEllipseAtMouse(): Draws the ellipse at cursor
    └── Mouse event handlers: Track mouse position
```

## Key Components

### Double Buffering
The application uses explicit double buffering to eliminate flickering:
```java
private BufferedImage backBuffer;
// All drawing operations are performed on backBuffer
// Final image is drawn to screen in one operation
```

### Complex Background
The background consists of:
- Vertical lines every 2 pixels (alternating between two shades of blue/cyan)
- Horizontal lines every 2 pixels (alternating between two shades of pink/purple)
- Semi-transparent gradient overlay

### Mouse Event Handling
The panel implements both `MouseMotionListener` and `MouseListener`:
- `mouseMoved()` and `mouseDragged()`: Update ellipse position
- `mouseExited()`: Hide ellipse when mouse leaves the window

## Visual Design

The application features a vibrant neon aesthetic with:
- Dark base background (near-black)
- Bright cyan and blue vertical lines
- Bright pink and purple horizontal lines
- Semi-transparent cyan ellipse with yellow outline
- All graphics rendered with antialiasing for smooth edges

## License

Educational project - Free to use and modify

## Author

Created as part of SPbPU Java course assignment

