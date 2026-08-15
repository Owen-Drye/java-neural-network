package com.owendrye.layer;

import com.owendrye.math.Matrix;

public abstract class AbstractLayer implements Layer {

    protected Matrix out = null;
    private final int size;


    public AbstractLayer(int size) {
        this.size = size;
    }

    @Override
    public int getSize() {
        return size;
    }


    public Matrix getOut(){
        return Matrix.copy(out);
    }




}
