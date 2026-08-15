package com.owendrye.environments.bird.entities;


import com.owendrye.layer.Activation;
import com.owendrye.layer.NormalizingLayer;
import com.owendrye.math.Matrix;
import com.owendrye.model.GeneticModel;

import java.util.List;
import java.util.ListIterator;

public class AIPlayer extends Player {
    private final GeneticModel model;
    private double inGameScore;

    private boolean isDead = false;

    public AIPlayer(double x, double y) {
        super(x, y);
        GeneticModel.Builder modelBuilder = new GeneticModel.Builder();
        modelBuilder.addInput(3);
        modelBuilder.addNeural(4);
        modelBuilder.addNormalizing(Activation.SIGMOID);
        modelBuilder.addNeural(1);
        modelBuilder.addNormalizing(Activation.SIGMOID);

        this.model =  modelBuilder.build();
    }

    public AIPlayer(double x, double y, GeneticModel model) {
        super(x, y);
        this.model = model;
    }

    public void update(double delta, double gapPosition, double pipeX) {
        super.update(delta);
        double result = model.compute(Matrix.wrap(new double[]{gapPosition / 800, pipeX / 400, getCenterY() / 800})).get(0, 0);


        if (result >= 0.5){
            jump();
        }

    }

    @Override
    public void die(){
        model.setScore(inGameScore);
        isDead = true;
    }

    public GeneticModel getModel() {
        return model;
    }

    public void setScore(double score) {
        inGameScore = score;
    }

    public void increaseScore(double score) {
        inGameScore += score;
    }



    @Override
    public boolean isDead() {
        return isDead;
    }




}
