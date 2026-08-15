package com.owendrye.environments.bird;


import com.owendrye.environments.bird.entities.AIPlayer;
import com.owendrye.environments.bird.entities.Player;
import com.owendrye.layer.NormalizingLayer;
import com.owendrye.model.GeneticModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Training {
    private static final double MUTATION_RATE = 0.1;
    private List<AIPlayer> pool;

    private int poolSize;

    private double initialX;
    private double initialY;

    public Training(List<AIPlayer> pool, double intialX, double intialY) {
        this.pool = pool;
        this.poolSize = pool.size();
        this.initialX = intialX;
        this.initialY = intialY;
    }

    public void regeneratePool() {
        List<AIPlayer> bestPlayers = getNBest(pool, poolSize / 10);
        pool.clear();


        Random rand = new Random();

        for (int i = 0; i < poolSize; i++) {
            AIPlayer a = bestPlayers.get(rand.nextInt(bestPlayers.size()));
            AIPlayer b = bestPlayers.get(rand.nextInt(bestPlayers.size()));
            GeneticModel merged = GeneticModel.combine(a.getModel(), b.getModel());
            merged.mutate(MUTATION_RATE);
            pool.add(new AIPlayer(initialX, initialY, merged));
        }
    }


    private static AIPlayer getBest(List<AIPlayer> pool) {
        AIPlayer best = null;
        for (AIPlayer aiPlayer : pool) {
            if (best == null) best = aiPlayer;
            else {
                if (best.getModel().getScore() < aiPlayer.getModel().getScore()) {
                    best = aiPlayer;
                }
            }
        }
        return best;
    }

    private static List<AIPlayer> getNBest(List<AIPlayer> pool, int n){
        List<AIPlayer> poolCopy = new ArrayList<>(pool);
        List<AIPlayer> best = new ArrayList<>();
        for (int i = 0; i < n; i++){
            AIPlayer b = getBest(poolCopy);
            best.add(b);
            poolCopy.remove(b);
        }

        return best;
    }
}
