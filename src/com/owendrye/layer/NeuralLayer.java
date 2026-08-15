package com.owendrye.layer;

import com.owendrye.math.Matrix;

/// Neural layer with weights and biases
public final class NeuralLayer extends AbstractLayer {

    private Matrix weights;
    private Matrix biases;

    private final Layer previousLayer;


    public NeuralLayer(int size, Layer previousLayer, boolean randomize) {
        super(size);

        this.out = new Matrix(size, 1, false);

        this.previousLayer = previousLayer;

        weights = new Matrix(getSize(), previousLayer.getSize(), randomize);
        biases = new Matrix(size, 1, randomize);

    }

    @Override
    public NeuralLayer copy(Layer previousLayer) {
        NeuralLayer layer = new NeuralLayer(getSize(), previousLayer, false);
        layer.setWeights(weights);
        layer.setBiases(biases);

        return layer;
    }

    public void setWeights(Matrix weights){
        this.weights = Matrix.copy(weights);
    }

    public void setBiases(Matrix biases){
        this.biases = Matrix.copy(biases);
    }

    public Matrix getWeights(){
        return Matrix.copy(weights);
    }

    public Matrix getBiases(){
        return Matrix.copy(biases);
    }

    @Override
    public void compute() {

        Matrix result = weights.multiply(previousLayer.getOut());

        out = result.sum(biases);
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        return sb.toString();
    }

}
