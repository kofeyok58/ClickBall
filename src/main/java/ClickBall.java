import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;


public class ClickBall  extends Application{

    private boolean jumping = false;
    private double angle = 0;
    private double amplitude = 100;
    private final double speed = 0.05;
    private int index = 0;
    @Override
    public void start(Stage stage){

        Pane root = new Pane();
        Scene scene = new Scene(root, 600, 800);


        Color[] colors = {
                Color.RED,
                Color.ORANGE,
                Color.YELLOW,
                Color.GREEN,

        };

        Color[] colors2 = {
                Color.DARKORANGE,
                Color.CRIMSON,
                Color.LEMONCHIFFON,
                Color.CADETBLUE
        };


        // Шар
        Circle ball = new Circle(30, Color.RED);
        ball.setCenterX(300);
        ball.setCenterY(750);
        Circle ball2 = new Circle(30, Color.DARKORANGE);
        ball2.setCenterX(500);
        ball2.setCenterY(400);


        root.getChildren().add(ball);
        root.getChildren().add(ball2);

        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long l) {
                if(!jumping) return;

                angle += speed;

                double y = 600 - Math.sin(angle) * amplitude;
                ball.setCenterY(y);
                ball2.setCenterX(y - 100);

                if(angle >= Math.PI){
                    jumping = false;
                    angle = 0;
                    ball.setCenterY(750);
                    ball2.setCenterY(400);
                }
            }
        };

        timer.start();

        ball.addEventFilter(MouseEvent.MOUSE_CLICKED, e-> {
            if(!jumping){
                jumping = true;
                index += 1;
                if (index >= colors.length){
                    index = 0;
                }
                amplitude = 150 + Math.random() * 300;
                ball.setFill(colors[index]);
                ball2.setFill(colors2[index]);

            }
        });
        ball2.addEventFilter(MouseEvent.MOUSE_CLICKED, e-> {
            if(!jumping){
                jumping = true;
                index += 1;
                if (index >= colors2.length){
                    index = 0;
                }
                amplitude = 150 + Math.random() * 300;
                ball.setFill(colors[index]);
                ball2.setFill(colors2[index]);

            }
        });

        // Движение по горизонтали за мышкой

        scene.setOnMouseMoved(e -> {
            double x = e.getX();

            // Ограничение по размеру что бы шарик не вываливался за пределы поля
            double radius = ball.getRadius();
            if( x < radius) x = radius;
            if ( x > scene.getWidth() - radius) x = scene.getWidth() - radius;

            ball.setCenterX(x);

        });

        scene.setFill(Color.SKYBLUE);
        stage.setTitle("Кликающий шар");
        stage.setScene(scene);
        stage.show();
    }

}
