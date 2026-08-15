package com.owendrye.layer;

import java.util.function.Function;

public enum Activation {
    SIGMOID {
        @Override
        public Function<Double, Double> derivative() {
            return i -> apply(i) * (1 - apply(i));
        }

        @Override
        public double apply(double a){
            return  1/(1 + Math.exp(-a));
        }
    };

    public abstract Function<Double, Double> derivative();

    public abstract double apply(double a);
}
