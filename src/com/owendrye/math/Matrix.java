package com.owendrye.math;


import java.util.Arrays;
import java.util.Random;

public final class Matrix {
    private final double[][] matrix;

    private static final Random random = new Random();

    private Matrix(double[][] matrix) {
        this.matrix = matrix;
    }

    /// Creates a matrix
    /// @param m the rows
    /// @param n the columns
    /// @param randomize randomize matrix entries or leave them to be zero
    public Matrix(int m, int n, boolean randomize) {
        matrix = new double[m][n];
        if (randomize) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    matrix[j][i] = random.nextDouble() * 2 - 1;
                }
            }
        }

    }

    public static Matrix copy(Matrix matrix){
        return wrap(matrix.matrix);
    }

    /// Wrap a 2d array into a Matrix instance
    /// @param matrix the 2d array
    public static Matrix wrap(double[][] matrix) {
        double[][] newMatrix = new double[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            newMatrix[i] = Arrays.copyOf(matrix[i], matrix[i].length);;
        }

        return new Matrix(newMatrix);
    }

    /// Wrap a 1d array (vector) into a Matrix instance
    /// @param vector the 1d array
    public static Matrix wrap(double[] vector) {
        double[][] newMatrix = new double[vector.length][1];
        for (int i = 0; i < vector.length; i++) {
            newMatrix[i][0] = vector[i];
        }

        return new Matrix(newMatrix);
    }


    public int rows() {
        return matrix.length;
    }
    public int cols() {
        return matrix[0].length;
    }

    public void set(int m, int n, double value) {
        matrix[m][n] = value;
    }

    public double get(int m, int n) {
        return matrix[m][n];
    }

    public double[] getCol(int n){
        double[] col = new double[rows()];
        for (int i = 0; i < rows(); i++) {
            col[i] = get(i, n);
        }

        return col;
    }

    public double[] getRow(int m){
        return Arrays.copyOf(matrix[m], matrix[m].length);
    }

    public Matrix flatten(){
        double[] vector = new double[rows()*cols()];
        for (int i = 0; i < rows(); i++) {
            System.arraycopy(getRow(i), 0, vector, i * cols(), cols());
        }

        return Matrix.wrap(vector);
    }

    public Matrix multiply(Matrix m) throws IllegalArgumentException {
//        if (cols() != m.rows() || rows() != m.cols()) {
//            throw new IllegalArgumentException("Dimension error");
//        }

        double[][] newMatrix = new double[rows()][m.cols()];
        for (int i = 0; i < newMatrix.length; i++) {
            for (int j = 0; j < newMatrix[i].length; j++) {
                newMatrix[i][j] = dot(getRow(i), m.getCol(j));
            }
        }
        return new Matrix(newMatrix);
    }


    public Matrix sum(Matrix m) throws IllegalArgumentException {
        if (rows() != m.rows() || cols() != m.cols()) {
            throw new IllegalArgumentException("Dimension error");
        }
        double[][] newMatrix = new double[rows()][cols()];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                newMatrix[i][j] = matrix[i][j] + m.get(i, j);
            }
        }

        return new Matrix(newMatrix);
    }

    private double dot(double[] a, double[] b) {
        if (a.length != b.length) {
            throw new IllegalArgumentException("Arrays must have same length for dot product");
        }
        double sum = 0.0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i] * b[i];
        }

        return sum;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < rows(); i++) {
            StringBuilder row = new StringBuilder();
            for (int j = 0; j < cols(); j++) {
                row.append(matrix[i][j]).append(" ");
            }
            sb.append(row.toString()).append("\n");
        }
        return sb.toString();
    }

}
