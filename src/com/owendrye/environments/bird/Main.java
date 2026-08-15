package com.owendrye.environments.bird;

import com.owendrye.environments.bird.entities.AIPlayer;
import com.owendrye.environments.bird.entities.Pipe;
import com.owendrye.environments.bird.entities.Player;
import com.owendrye.environments.bird.entities.Updateable;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

import java.util.*;


public final class Main extends Application {

    private static final int POOL_SIZE = 1000;

    @Override
    public void start(Stage primaryStage) {

        Pane root = new Pane();
        Scene scene = new Scene(root);
        root.setStyle("-fx-background-color: skyblue;");

        List<AIPlayer> pool = new ArrayList<AIPlayer>();
        for (int i = 0; i < POOL_SIZE; i++){
            pool.add(new AIPlayer(150, 400));
            root.getChildren().add(pool.get(i));
        }

        Training training = new Training(pool, 150, 400);

        Pipe pipe = new Pipe(500, 100, 700, 800);

        root.getChildren().add(pipe);


//        scene.setOnKeyPressed(event -> {
//            if (event.getCode() == KeyCode.SPACE) {
//                player.jump();
//            }
//        });


        AnimationTimer timer = new AnimationTimer() {
            private long lastTime = 0;
            double elapsedTime = 0;

            @Override
            public void handle(long now) {
                if (lastTime == 0) { lastTime = now; return; }
                double deltaSeconds = (now - lastTime) / 1_000_000_000.0;
                lastTime = now;
                elapsedTime += deltaSeconds;


                pipe.update(deltaSeconds);
                boolean allDead = true;
                for (AIPlayer p : pool) {
                    p.update(deltaSeconds, pipe.getGapPosition(), pipe.getX());
                    if (pipe.contains(p) || p.getCenterY() <= 0 || p.getCenterY() >= 800) {
                        if (!p.isDead()) {
                            p.increaseScore(elapsedTime * 10);
                        }
                        p.die();
                    }
                    if (p.getCenterX() >= pipe.getX() && p.getCenterX() <= pipe.getX() + 10) {
                        //p.increaseScore(100);
                    }

                    if (!p.isDead()){
                        allDead = false;
                    } else {
                        root.getChildren().remove(p);
                    }
                }

                if (allDead) {
                    training.regeneratePool();
                    elapsedTime = 0;
                    for (int i = 0; i < POOL_SIZE; i++){
                        root.getChildren().add(pool.get(i));
                    }
                    pipe.die();
                }

            }
        };
        timer.start();

        primaryStage.setScene(scene);
        primaryStage.setWidth(400);
        primaryStage.setHeight(800);
        primaryStage.setResizable(false);
        primaryStage.setTitle("Bird");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }





}
