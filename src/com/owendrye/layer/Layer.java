package com.owendrye.layer;

import com.owendrye.math.Matrix;

/// Neural network layer
public interface Layer {
    int getSize();
    /// Computes out for that layer
    void compute();
    Matrix getOut();
    /// Deep copy of layer (previousLayer can be null for input layers)
    Layer copy(Layer previousLayer);
}
