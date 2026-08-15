package com.owendrye.model;


import com.owendrye.layer.Layer;
import com.owendrye.math.Matrix;

import java.util.List;

public class RegressionModel extends AbstractModel {
    public RegressionModel(List<Layer> layers) {
        super(layers);
    }

    public void train(List<Matrix> inputs, List<Matrix> outputs) {
        for (Matrix input : inputs) {

        }
    }
}
