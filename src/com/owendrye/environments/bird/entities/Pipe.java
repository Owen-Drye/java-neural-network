package com.owendrye.environments.bird.entities;


import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;

import java.util.Random;

public class Pipe extends Group implements Updateable{
    private Rectangle topPipe;
    private Rectangle bottomPipe;

    private double x;
    private int screenWidth;

    private static final int GAP = 200;
    private static final double WIDTH = 100d;
    private static final Paint COLOR = Color.GREEN;
    private static final double XVEL = 200;

    private double initialX;
    private Random rand = new Random();
    private double gapPosition;
    private int gapRangeMin;
    private int gapRangeMax;

    private int screenHeight;



    public Pipe(double x, int gapRangeMin, int gapRangeMax, int screenHeight) {
        this.x = x;
        initialX = x;

        this.gapRangeMin = gapRangeMin;
        this.gapRangeMax = gapRangeMax;

        this.screenHeight = screenHeight;


        topPipe = new Rectangle(x, 0d, WIDTH, gapPosition);
        bottomPipe = new Rectangle(x, gapPosition + GAP, WIDTH, screenHeight -  gapPosition - GAP);

        randomizeGap();

        topPipe.setFill(COLOR);
        bottomPipe.setFill(COLOR);

        getChildren().addAll(topPipe, bottomPipe);
    }

    @Override
    public void update(double delta) {
        x -= XVEL * delta;
        topPipe.setX((int)x);
        bottomPipe.setX((int)x);

        if (x <= -WIDTH - 10){
            die();
        }
    }

    public void die(){
        x = initialX;
        randomizeGap();
    }

    public void randomizeGap(){
        gapPosition = rand.nextInt(gapRangeMin,  gapRangeMax - GAP);
        topPipe.setHeight(gapPosition);
        bottomPipe.setHeight(screenHeight -  gapPosition - GAP);
        bottomPipe.setY(gapPosition + GAP);
    }


    @Override
    public boolean isDead() {
        return x <= -WIDTH - 10;
    }

    public double getGapPosition() {
        return gapPosition;
    }

    public double getX() {
        return x;
    }


    public boolean contains(Shape shape) {
        Shape intersectionTop = Shape.intersect(shape, topPipe);
        Shape intersectionBottom = Shape.intersect(shape, bottomPipe);
        return intersectionTop.getBoundsInLocal().getWidth() != -1 || intersectionBottom.getBoundsInLocal().getWidth() != -1;
    }
}
