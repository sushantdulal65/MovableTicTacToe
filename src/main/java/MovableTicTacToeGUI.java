import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashSet;
import java.util.Set;
import javafx.scene.input.KeyCode;
import javafx.animation.AnimationTimer;

public class MovableTicTacToeGUI extends Application {
    private final Set<KeyCode> activeKeys = new HashSet<>();
    public void start(Stage primaryStage)
    {
        int wid=300,hei = 300;
        Line line1 = new Line(100,0,100,300);
        Line line2 = new Line(200,0,200,300);
        Line line3 = new Line(0,100,300,100);
        Line line4 = new Line(0,200,300,200);
        Rectangle rect = new Rectangle(0,0,300,300);
        rect.setStroke(Color.BLACK);
        rect.setFill(null);
        Group root = new Group(line1,line2,line3,line4,rect);
        Scene scene = new Scene(root, wid,hei, Color.SNOW);

        scene.setOnKeyPressed(event -> activeKeys.add(event.getCode()));
        scene.setOnKeyReleased(event -> activeKeys.remove(event.getCode()));
        System.out.println(activeKeys);

        final int SPEED = 2;
        final int BOARD_SIZE = 300;

        AnimationTimer gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                double x = root.getTranslateX();
                double y = root.getTranslateY();

                if (activeKeys.contains(KeyCode.UP))    y -= SPEED;
                if (activeKeys.contains(KeyCode.DOWN))  y += SPEED;
                if (activeKeys.contains(KeyCode.LEFT))  x -= SPEED;
                if (activeKeys.contains(KeyCode.RIGHT)) x += SPEED;

                // Clamp so the board stays inside the scene
                double maxX = scene.getWidth()  - BOARD_SIZE;
                double maxY = scene.getHeight() - BOARD_SIZE;
                x = Math.max(0, Math.min(x, maxX));
                y = Math.max(0, Math.min(y, maxY));

                root.setTranslateX(x);
                root.setTranslateY(y);
            }
        };
        gameLoop.start();


        primaryStage.setTitle("Tic Tac Toe");
        primaryStage.setScene(scene);
        primaryStage.setMaximized(true);
        primaryStage.show();
    }
}
