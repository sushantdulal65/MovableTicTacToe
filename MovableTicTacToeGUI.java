// Author: Sushant, Catherine, Matthew
// Movable Tic Tac Toe with a twist (JavaFX)
//
// Both players use the MOUSE and take turns: Player 1 = X, Player 2 = O.
// THE TWIST: clicking OUTSIDE the board loses your turn!
// Arrow keys move the board | R restarts
// Background: light red = X's turn, light blue = O's turn.

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class MovableTicTacToeGUI extends Application {

    private static final int CELL = 100;
    private static final int BOARD_SIZE = 300;

    //Speed and acceleration constants
    private static final double ACCELERATION = 0.5; // How fast the board speeds up
    private static final double FRICTION = 0.9;    // How fast the board slows down (drag)
    private static final double MAX_SPEED = 10.0;   // Speed limit

    private static final Color X_TINT = Color.web("#ffd6d6");   // light red
    private static final Color O_TINT = Color.web("#d6e4ff");   // light blue
    private static final Color NEUTRAL = Color.SNOW;

    private final Set<KeyCode> activeKeys = new HashSet<>();

    //Velocity variables for acceleration
    private double velocityX = 0;
    private double velocityY = 0;

    // 0 = empty, 1 = Player 1 (X), 2 = Player 2 (O)
    private final int[] board = new int[9];

    private final int[][] winCom = {
        {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
        {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
        {0, 4, 8}, {2, 4, 6}
    };

    private int turn = 1;
    private boolean gameOver = false;

    private Stage stage;
    private Scene scene;
    private final Group marksLayer = new Group();

    // ---------- Drawing helpers ----------
    private Group createCross(int col, int row) {
        double left = col * CELL;
        double top = row * CELL;
        Line a = new Line(left + 25, top + 25, left + 75, top + 75);
        Line b = new Line(left + 75, top + 25, left + 25, top + 75);
        a.setStroke(Color.BLACK);
        b.setStroke(Color.BLACK);
        a.setStrokeWidth(4);
        b.setStrokeWidth(4);
        return new Group(a, b);
    }

    private Circle createCircle(int col, int row) {
        Circle c = new Circle(col * CELL + 50, row * CELL + 50, 25);
        c.setFill(null);
        c.setStroke(Color.BLACK);
        c.setStrokeWidth(4);
        return c;
    }

    private void drawWinLine(int first, int last) {
        Line line = new Line((first % 3) * CELL + 50, (first / 3) * CELL + 50,
                (last % 3) * CELL + 50, (last / 3) * CELL + 50);
        line.setStroke(Color.RED);
        line.setStrokeWidth(5);
        marksLayer.getChildren().add(line);
    }

    // ---------- Status helpers ----------
    private String playerName(int p) {
        return p == 1 ? "Player 1 (X)" : "Player 2 (O)";
    }

    private void updateTitle(String text) {
        stage.setTitle("Tic Tac Toe - " + text);
    }

    // red tint on X's turn, blue tint on O's turn, neutral when the game is over
    private void updateBackground() {
        if (gameOver) {
            scene.setFill(NEUTRAL); 
        }else {
            scene.setFill(turn == 1 ? X_TINT : O_TINT);
        }
    }

    // ---------- Game logic ----------
    private int[] findWin() {
        for (int[] w : winCom) {
            if (board[w[0]] != 0
                    && board[w[0]] == board[w[1]]
                    && board[w[0]] == board[w[2]]) {
                return w;
            }
        }
        return null;
    }

    private boolean isDraw() {
        for (int v : board) {
            if (v == 0) {
                return false;
            }
        }
        return true;
    }

        // Shows a pop-up window with the result of the game
private void showResultPopup(String message) {
    Platform.runLater(() -> {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Game Over");
        alert.setHeaderText(message);
        alert.setContentText("Press R to play again.");
        alert.showAndWait();
    });
}

    // Places the current player's mark at index (0-8) and handles win / draw / turn change.
    // Callers must already have checked that the cell is empty.
    private void makeMove(int index) {
        int col = index % 3;
        int row = index / 3;

        board[index] = turn;
        Node mark = (turn == 1) ? createCross(col, row) : createCircle(col, row);
        marksLayer.getChildren().add(mark);

        // win check BEFORE the turn flips, so "turn" is still the player who just moved
        int[] win = findWin();
        if (win != null) {
            drawWinLine(win[0], win[2]);
            gameOver = true;
            updateBackground();
            updateTitle(playerName(turn) + " wins! Press R to restart");
            showResultPopup(playerName(turn) + " wins!");
            return;
        }

        if (isDraw()) {
            gameOver = true;
            updateBackground();
            updateTitle("Draw! Press R to restart");
            showResultPopup("It's a draw!");
            return;
        }

        turn = turn % 2 + 1;
        updateBackground();
        updateTitle(playerName(turn) + " turn");
    }



    // Mouse is used by BOTH players: it acts for whoever's turn it is
    private void handleMouse(double boardX, double boardY) {
        if (gameOver) {
            return;
        }

        boolean outside = boardX < 0 || boardX >= BOARD_SIZE || boardY < 0 || boardY >= BOARD_SIZE;
        if (outside) {
            // THE TWIST: clicking outside the board forfeits the turn
            int loser = turn;
            turn = turn % 2 + 1;
            updateBackground();
            updateTitle(playerName(loser) + " clicked outside - turn lost! " + playerName(turn) + " turn");
            return;
        }

        int index = (int) (boardY / CELL) * 3 + (int) (boardX / CELL);
        if (board[index] != 0) {
            updateTitle("Square already taken! " + playerName(turn) + " go again");
            return;
        }
        makeMove(index);
    }

    private void resetGame() {
        Arrays.fill(board, 0);
        marksLayer.getChildren().clear();
        turn = 1;
        gameOver = false;
        updateBackground();
        updateTitle(playerName(turn) + " turn");
    }

    // ---------- JavaFX setup ----------
    @Override
    public void start(Stage primaryStage) {
        stage = primaryStage;

        Line line1 = new Line(100, 0, 100, 300);
        Line line2 = new Line(200, 0, 200, 300);
        Line line3 = new Line(0, 100, 300, 100);
        Line line4 = new Line(0, 200, 300, 200);
        Rectangle rect = new Rectangle(0, 0, BOARD_SIZE, BOARD_SIZE);
        rect.setStroke(Color.BLACK);
        rect.setFill(null);

        Group root = new Group(line1, line2, line3, line4, rect, marksLayer);
        
        // Watermark which sits at the bottom of the screen and does not move with the board
        Text watermark = new Text("Made by SCC");
        watermark.setFont(Font.font(16));
        watermark.setFill(Color.GRAY);
        watermark.setOpacity(0.7);

        // outer holds the board (root) and the watermark
        Group outer = new Group(root, watermark);
        scene = new Scene(outer, BOARD_SIZE, BOARD_SIZE, NEUTRAL);

        // Keep the watermark centered horizontally and near the bottom, even when the window is maximized
        watermark.xProperty().bind(scene.widthProperty().subtract(watermark.getLayoutBounds().getWidth()).divide(2));
        watermark.yProperty().bind(scene.heightProperty().subtract(15));

        scene.setOnKeyPressed(event -> {
            KeyCode code = event.getCode();
            activeKeys.add(code);
            if (code == KeyCode.R) {
                resetGame();
            }
        });
        scene.setOnKeyReleased(event -> activeKeys.remove(event.getCode()));

        scene.setOnMouseClicked(event -> {
            double boardX = event.getX() - root.getTranslateX();
            double boardY = event.getY() - root.getTranslateY();
            handleMouse(boardX, boardY);
        });

        AnimationTimer gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                double x = root.getTranslateX();
                double y = root.getTranslateY();

                //Apply acceleration based on active keys
                if (activeKeys.contains(KeyCode.UP) || activeKeys.contains(KeyCode.W)) velocityY -= ACCELERATION;
                if (activeKeys.contains(KeyCode.DOWN) || activeKeys.contains(KeyCode.S)) velocityY += ACCELERATION;
                if (activeKeys.contains(KeyCode.LEFT) || activeKeys.contains(KeyCode.A)) velocityX -= ACCELERATION;
                if (activeKeys.contains(KeyCode.RIGHT) || activeKeys.contains(KeyCode.D)) velocityX += ACCELERATION;

                //Apply friction when no keys are pressed
                if (!activeKeys.contains(KeyCode.UP) && !activeKeys.contains(KeyCode.W)
                        && !activeKeys.contains(KeyCode.DOWN) && !activeKeys.contains(KeyCode.S)) {
                    velocityY *= FRICTION;
                }
                if (!activeKeys.contains(KeyCode.LEFT) && !activeKeys.contains(KeyCode.A)
                        && !activeKeys.contains(KeyCode.RIGHT) && !activeKeys.contains(KeyCode.D)) {
                    velocityX *= FRICTION;
                }

                //Clamp velocity to max speed
                velocityX = Math.max(-MAX_SPEED, Math.min(velocityX, MAX_SPEED));
                velocityY = Math.max(-MAX_SPEED, Math.min(velocityY, MAX_SPEED));

                //Apply velocity to position
                x += velocityX;
                y += velocityY;

                double maxX = scene.getWidth() - BOARD_SIZE;
                double maxY = scene.getHeight() - BOARD_SIZE;

                //Stop movement if hitting the boundaries
                if (x <= 0) { x = 0; velocityX = 0; }
                if (x >= maxX) { x = maxX; velocityX = 0; }
                if (y <= 0) { y = 0; velocityY = 0; }
                if (y >= maxY) { y = maxY; velocityY = 0; }

                root.setTranslateX(x);
                root.setTranslateY(y);
            }
        };
        gameLoop.start();

        primaryStage.setScene(scene);
        primaryStage.setMaximized(true);
        resetGame();
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
