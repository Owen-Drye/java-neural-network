package com.owendrye.model;


import com.owendrye.layer.*;
import com.owendrye.math.Matrix;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public abstract class AbstractModel implements Model {

    private final List<Layer> layers;

    public AbstractModel(List<Layer> layers) {
        this.layers = new ArrayList<>();
        Layer previousLayer = null;
        for (Layer layer : layers) {
            Layer newLayer = layer.copy(previousLayer);
            this.layers.add(newLayer);
            previousLayer = newLayer;
        }

    }


    @Override
    public Matrix compute(Matrix inputs) {
        if (layers.getFirst().getSize() != inputs.rows()){
            throw new IllegalArgumentException();
        }
        ((InputLayer) layers.getFirst()).setInputs(inputs);
        for(Layer layer : layers) {
            layer.compute();
        }

        return layers.getLast().getOut();
    }
    
    public List<Layer> getLayers() {
        return List.copyOf(layers);
    }

    public List<NeuralLayer> getNeuralLayers() {
        List<NeuralLayer> neuralLayers = new ArrayList<>();
        for(Layer layer : layers) {
            if (layer instanceof NeuralLayer) {
                neuralLayers.add((NeuralLayer) layer);
            }
        }
        
        return List.copyOf(neuralLayers);
    }


    /// Abstract builder for a model
    public abstract static class Builder {
        protected final List<Layer> layers = new ArrayList<>();

        public Builder addNormalizing(Activation activation) {
            layers.add(new NormalizingLayer(activation, layers.getLast()));
            return this;
        }

        public Builder addInput(int size) {
            if (!layers.isEmpty()) {
                throw new IllegalStateException("Cannot add input layer anywhere other than 1st position");
            }

            layers.add(new InputLayer(size));

            return this;
        }

        public Builder addNeural(int size){

            layers.add(new NeuralLayer(size, layers.getLast(), true));

            return this;
        }

        public abstract Model build();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Layer layer : layers) {
            sb.append(layer.toString());
            sb.append("\n");
        }

        return sb.toString();
    }
}
