package com.owendrye.model;


import com.owendrye.math.Matrix;

import java.util.List;

public interface Model {
    /// Returns a matrix of the output of the model given an input
    /// @param input the input in matrix form
    Matrix compute(Matrix input) throws IllegalArgumentException;
}
