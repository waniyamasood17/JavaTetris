# 🎮 Tetris Game

A classic Tetris game implementation built with Java and JavaFX, featuring colorful tetrominoes, line clearing mechanics, and persistent high score tracking.

## 🎯 Features

- **Classic Tetris Gameplay**: Drop and rotate tetrominoes to clear lines
- **7 Different Tetromino Types**: I, O, T, S, Z, J, and L pieces with unique colors
- **Line Clearing System**: Clear complete horizontal lines to score points
- **Score Tracking**: Real-time score display and line count
- **High Score Persistence**: Automatically saves and displays your best score
- **Smooth Controls**: Responsive keyboard controls for movement and rotation
- **Modern UI**: Clean, colorful interface with JavaFX graphics

## 🎮 How to Play

### Controls
- **←** (Left Arrow): Move tetromino left
- **→** (Right Arrow): Move tetromino right  
- **↓** (Down Arrow): Move tetromino down faster
- **↑** (Up Arrow): Rotate tetromino clockwise

### Gameplay
1. Tetrominoes fall from the top of the playing field
2. Use arrow keys to move and rotate pieces
3. Fill complete horizontal lines to clear them and score points
4. Game ends when tetrominoes reach the top of the playing field
5. Try to beat your high score!

### Scoring
- **5 points** per line cleared
- High scores are automatically saved to `highscore.txt`

## 🏗️ Project Structure

```
src/main/java/OurTetrisGame/
├── GameMain.java          # Main application class and game loop
├── Grid.java              # Game grid management and line clearing
├── Tetromino.java         # Tetromino movement and rotation logic
├── TypeOfTetromino.java   # Enum defining all 7 tetromino types
├── Score.java             # Score tracking system
├── FileHandler.java       # High score file I/O operations
├── Displaceable.java      # Interface for movable objects
└── DirectionChanger.java  # Interface for rotatable objects
```

## 🚀 Getting Started

### Prerequisites
- **Java 22** or higher
- **Maven** 3.6 or higher
- **JavaFX** (included in project dependencies)

### Installation & Running

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd Git_Tetris
   ```

2. **Run with Maven**
   ```bash
   mvn clean javafx:run
   ```

3. **Alternative: Compile and run manually**
   ```bash
   mvn clean compile
   java --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.fxml -cp target/classes OurTetrisGame.GameMain
   ```

## 🛠️ Technical Details

### Architecture
- **Object-Oriented Design**: Clean separation of concerns with dedicated classes for each game component
- **Interface-Based**: Uses `Displaceable` and `DirectionChanger` interfaces for flexible movement system
- **MVC Pattern**: Model (game logic), View (JavaFX UI), Controller (input handling)

### Key Components

#### GameMain.java
- Main application entry point
- Manages game loop and scene transitions
- Handles keyboard input and game state

#### Grid.java
- 10×20 playing field management
- Line clearing and collision detection
- Visual rendering of the game board

#### Tetromino.java
- Individual piece logic and movement
- Rotation mechanics (90° clockwise)
- Collision detection with grid boundaries

#### TypeOfTetromino.java
- Enum defining all 7 standard tetromino shapes
- Each type has unique color and shape matrix
- Includes: I (cyan), O (yellow), T (orange), S (aquamarine), Z (hot pink), J (medium slate blue), L (crimson)

### Dependencies
- **JavaFX Controls**: UI components and graphics
- **JavaFX FXML**: Scene management
- **JUnit 5**: Testing framework (for future test development)

## 📊 Game Statistics

- **Grid Size**: 10 columns × 20 rows
- **Block Size**: 30×30 pixels
- **Game Speed**: 500ms per frame
- **Tetromino Types**: 7 (I, O, T, S, Z, J, L)
- **Scoring**: 5 points per line cleared

## 🎨 Visual Design

- **Colorful Tetrominoes**: Each piece type has a distinct color
- **Grid Lines**: Gray borders for clear visual separation
- **Score Display**: Real-time score and line count in the top-right
- **Welcome Screen**: Shows current high score before starting
- **Game Over Screen**: Displays final score and updates high score

## 🔧 Development

### Building from Source
```bash
mvn clean compile
```

### Running Tests
```bash
mvn test
```

### Creating JAR
```bash
mvn clean package
```

## 📝 File Structure

```
Git_Tetris/
├── README.md              # This file
├── pom.xml               # Maven configuration
├── highscore.txt         # High score storage
├── user_data.txt         # User data (if applicable)
├── mvnw                  # Maven wrapper (Unix)
├── mvnw.cmd              # Maven wrapper (Windows)
└── src/
    └── main/
        ├── java/
        │   ├── module-info.java
        │   └── OurTetrisGame/     # Main game package
        └── resources/
            └── com/example/javafx_game/  # FXML resources
```

## 🎯 Future Enhancements

Potential improvements for future versions:
- [ ] Multiple difficulty levels
- [ ] Sound effects and background music
- [ ] Particle effects for line clearing
- [ ] Multiplayer support
- [ ] Custom tetromino themes
- [ ] Pause functionality
- [ ] Ghost piece preview
- [ ] Hold piece feature

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

## 👨‍💻 Author

Waniya Masood
Created with ❤️ using Java and JavaFX

---

**Enjoy playing Tetris!** 🎮✨
