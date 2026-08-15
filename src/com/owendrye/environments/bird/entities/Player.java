package com.owendrye.environments.bird.entities;


import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Player extends Circle implements Updateable {
    private static final int SIZE = 15;
    private static final Color COLOR = Color.YELLOW;
    private static final int GRAVITY = 600;
    private static final int JUMP_HEIGHT = 300;

    private double x;
    private double y;

    private double yVel;
    private double xVel;

    public Player(double x, double y) {
        this.x = x;
        this.y = y;
        super(x, y, SIZE, COLOR);
    }

    public void jump(){
        yVel = -JUMP_HEIGHT;
    }

    public void update(double delta){
        setCenterY(y);
        setCenterX(x);

        yVel += GRAVITY * delta;
        y += yVel * delta;
        x += xVel * delta;
    }

    @Override
    public boolean isDead() {
        return false;
    }

    public void die(){

    }

}
