package com.owendrye.layer;

import com.owendrye.math.Matrix;


public final class InputLayer extends AbstractLayer {

    public InputLayer(int size) {
        super(size);
    }

    public void setInputs(Matrix inputs) {
        out = inputs;
    }

    @Override
    public void compute() {

    }

    @Override
    public Layer copy(Layer previousLayer) {
        return new InputLayer(getSize());
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Input Layer [");

        sb.append(" • ".repeat(Math.max(0, getSize())));
        sb.append("]");

        return sb.toString();
    }
}
