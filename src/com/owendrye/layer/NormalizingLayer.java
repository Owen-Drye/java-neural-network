package com.owendrye.layer;

import com.owendrye.math.Matrix;

import java.util.function.Function;

/// Normalizing layer used to normalize activations of previous layer
public final class NormalizingLayer extends AbstractLayer {

    private final Activation activation;
    private final Layer previousLayer;

    public NormalizingLayer(Activation activation, Layer previousLayer) {
        super(previousLayer.getSize());
        this.activation = activation;
        this.previousLayer = previousLayer;
    }

    @Override
    public void compute() {
        out = Matrix.wrap(new double[getSize()]);
        Matrix previousOut = previousLayer.getOut();

        for (int i = 0; i < getSize(); i++) {
            out.set(i, 0, activation.apply(previousOut.get(i, 0)));
        }
    }

    @Override
    public NormalizingLayer copy(Layer previousLayer) {
        return new NormalizingLayer(activation, previousLayer);
    }


    @Override
    public String toString() {
        return activation.toString();
    }

}
