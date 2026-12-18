# Movable Tic-Tac-Toe

An interactive twist on classic Tic-Tac-Toe built with **Java** and **JavaFX**. Players place marks and navigate the board using real-time keyboard and mouse controls, with automated turn tracking, win detection, and draw conditions.

## Features

- **JavaFX GUI:** Responsive desktop interface built with JavaFX.
- **Keyboard & Mouse Controls:** Supports mouse clicks and keyboard movement.
- **Game Logic:** Manages player turns, win detection, and draw conditions.
- **Collaborative Project:** Built as a team project for CS-3360 (Object-Oriented Programming) at Troy University.

## Tech Stack

- **Language:** Java
- **UI Framework:** JavaFX

## Prerequisites

- **JDK** installed (JDK 21 or newer recommended)
- **JavaFX SDK** downloaded and extracted locally

## How to Run Locally (Windows)

1. Clone the repository:
  
   ```cmd
   git clone https://github.com/sushantdulal65/MovableTicTacToe.git
   cd MovableTicTacToe
   ```

2. Compile the Java file (replace the path with your local JavaFX SDK `lib` folder):
  
   ```cmd
   javac --module-path "C:\path\to\javafx-sdk\lib" --add-modules javafx.controls MovableTicTacToeGUI.java
   ```

3. Run the application:

   ```cmd
   java --module-path "C:\path\to\javafx-sdk\lib" --add-modules javafx.controls MovableTicTacToeGUI
   ```

## Files

- `MovableTicTacToeGUI.java` — Complete JavaFX GUI and game logic
