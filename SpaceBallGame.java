import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import java.util.Random;

public class SpaceBallGame extends Application {

    double ballX = 200, ballY = 200;
    double stepX = 4, stepY = 4;
    int score = 0;
    boolean isGameOver = false;

    @Override
    public void start(Stage primaryStage) {
        Pane root = new Pane();
        root.setStyle("-fx-background-color: #000022;");

        Random rand = new Random();
        for (int i = 0; i < 60; i++) {
            Circle star = new Circle(rand.nextInt(400), rand.nextInt(500), rand.nextDouble() * 1.5, Color.WHITE);
            root.getChildren().add(star);
        }

        Text scoreText = new Text(150, 40, "Score: 0");
        scoreText.setFont(Font.font("Monospaced", 25));
        scoreText.setFill(Color.YELLOW);

        Circle ball = new Circle(ballX, ballY, 10, Color.RED);
        Rectangle paddle = new Rectangle(150, 460, 100, 12);
        paddle.setFill(Color.CYAN);

        Text gameOverTxt = new Text(80, 250, "GAME OVER");
        gameOverTxt.setFont(Font.font("Verdana", 45));
        gameOverTxt.setFill(Color.WHITE);
        gameOverTxt.setVisible(false);

        Button btnRestart = new Button("Play Again");
        btnRestart.setLayoutX(165); 
        btnRestart.setLayoutY(280);
        btnRestart.setVisible(false);

        root.getChildren().addAll(scoreText, ball, paddle, gameOverTxt, btnRestart);

        root.setOnMouseMoved(e -> {
            if (!isGameOver) {
                paddle.setX(e.getX() - 50);
            }
        });

        AnimationTimer gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (!isGameOver) {
                    ballX += stepX;
                    ballY += stepY;

                    if (ballX < 10 || ballX > 390) stepX *= -1;
                    if (ballY < 10) stepY *= -1;

                    if (ball.getBoundsInParent().intersects(paddle.getBoundsInParent())) {
                        stepY *= -1;
                        ballY = paddle.getY() - 11;
                        score++;
                        scoreText.setText("Score: " + score);
                        stepX *= 1.03;
                        stepY *= 1.03;
                    }

                    if (ballY > 500) {
                        isGameOver = true;
                        gameOverTxt.setVisible(true);
                        btnRestart.setVisible(true);
                    }

                    ball.setCenterX(ballX);
                    ball.setCenterY(ballY);
                }
            }
        };

        gameLoop.start();

        btnRestart.setOnAction(e -> {
            score = 0;
            scoreText.setText("Score: 0");
            ballX = 200; ballY = 200;
            stepX = 4; stepY = 4;
            isGameOver = false;
            gameOverTxt.setVisible(false);
            btnRestart.setVisible(false);
        });

        Scene scene = new Scene(root, 400, 500);
        primaryStage.setTitle("Space Ball");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}