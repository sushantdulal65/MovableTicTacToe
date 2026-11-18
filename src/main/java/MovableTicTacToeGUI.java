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
        Line line1 = new Line(125,10,125,290);
        Line line2 = new Line(175,10,175,290);
        Line line3 = new Line(10,125,290,125);
        Line line4 = new Line(10,175,290,175);
        Rectangle rect = new Rectangle(60,70,250,60);
        rect.setStroke(Color.RED);
        rect.setStrokeWidth(2);
        rect.setFill(null);
        Group root = new Group(line1,line2,line3,line4,rect);
        Scene scene = new Scene(root, wid,hei, Color.SNOW);

        scene.setOnKeyPressed(event -> activeKeys.add(event.getCode()));
        scene.setOnKeyReleased(event -> activeKeys.remove(event.getCode()));
        System.out.println(activeKeys);

        final int SPEED = 2;

        AnimationTimer gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (activeKeys.contains(KeyCode.UP)) {
                    root.setTranslateY(root.getTranslateY() - SPEED);
                }
                if (activeKeys.contains(KeyCode.DOWN)) {
                    root.setTranslateY(root.getTranslateY() + SPEED);
                }
                if (activeKeys.contains(KeyCode.LEFT)) {
                    root.setTranslateX(root.getTranslateX() - SPEED);
                }
                if (activeKeys.contains(KeyCode.RIGHT)) {
                    root.setTranslateX(root.getTranslateX() + SPEED);
                }
            }
        };
        gameLoop.start();


        primaryStage.setTitle("Tic Tac Toe");
        primaryStage.setScene(scene);
        primaryStage.setMaximized(true);
        primaryStage.show();
    }
}
