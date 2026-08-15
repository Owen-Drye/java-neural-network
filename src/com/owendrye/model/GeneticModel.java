package com.owendrye.model;


import com.owendrye.layer.Layer;
import com.owendrye.layer.NeuralLayer;
import com.owendrye.math.Matrix;

import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class GeneticModel extends AbstractModel {

    private double score;

    public GeneticModel(List<Layer> layers) {
        super(layers);
    }

    /// Combine two models' weights and biases randomly
    /// @param a model A
    /// @param b model B
    public static GeneticModel combine(GeneticModel a, GeneticModel b){
        GeneticModel combinedModel = new GeneticModel(a.getLayers());
        List<NeuralLayer> combinedNeuralLayers = combinedModel.getNeuralLayers();

        Random rand = new Random();

        List<NeuralLayer> neuralLayersA = a.getNeuralLayers();
        List<NeuralLayer> neuralLayersB = b.getNeuralLayers();

        Iterator<NeuralLayer> iteratorA = neuralLayersA.iterator();
        Iterator<NeuralLayer> iteratorB = neuralLayersB.iterator();

        Iterator<NeuralLayer> combinedIteratorA = combinedNeuralLayers.iterator();


        while (iteratorA.hasNext() && iteratorB.hasNext() && combinedIteratorA.hasNext()) {

            NeuralLayer combinedLayer = combinedIteratorA.next();

            NeuralLayer aLayer = iteratorA.next();
            NeuralLayer bLayer = iteratorB.next();

            Matrix weightsA = aLayer.getWeights();
            Matrix weightsB = bLayer.getWeights();

            Matrix biasesA = aLayer.getBiases();
            Matrix biasesB = bLayer.getBiases();

            double[][] newWeights = new double[weightsA.rows()][weightsA.cols()];
            double[] newBiases = new double[biasesA.rows()];

            for (int i = 0; i < weightsA.rows(); i++) {
                for (int j = 0; j < weightsA.cols(); j++) {
                    if (rand.nextDouble() >= 0.5){
                        newWeights[i][j] = weightsA.get(i, j);
                    } else {
                        newWeights[i][j] = weightsB.get(i, j);
                    }
                }
            }

            for (int i = 0; i < biasesA.rows(); i++) {
                if (rand.nextDouble() >= 0.5){
                    newBiases[i] = biasesA.get(i, 0);
                } else  {
                    newBiases[i] = biasesB.get(i, 0);
                }

            }

            combinedLayer.setWeights(Matrix.wrap(newWeights));
            combinedLayer.setBiases(Matrix.wrap(newBiases));
        }


        return combinedModel;

    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getScore() {
        return score;
    }

    /// Chance to add a random double between -1 and 1 to all weights and biases with probability p
    /// @param p the probability to change the weight
    public void mutate(double p){
        Random rand = new Random();
        for (NeuralLayer l : getNeuralLayers()){
            Matrix newWeights = Matrix.copy(l.getWeights());
            Matrix newBiases = Matrix.copy(l.getBiases());

            for (int i = 0; i < l.getWeights().rows(); i++) {
                for (int j = 0; j < l.getWeights().cols(); j++) {
                    if (rand.nextDouble() < p){
                        newWeights.set(i, j, rand.nextDouble() * 2 - 1);
                    }
                }
            }

            for (int i = 0; i < l.getBiases().rows(); i++) {
                if (rand.nextDouble() < p){
                    newBiases.set(i, 0, rand.nextDouble() * 2 - 1);
                }
            }

            l.setWeights(newWeights);
            l.setBiases(newBiases);

        }
    }


    public static class Builder extends AbstractModel.Builder {

        @Override
        public GeneticModel build() {
            return new GeneticModel(layers);
        }
    }
}
