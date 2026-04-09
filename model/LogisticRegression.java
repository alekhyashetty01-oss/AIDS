package model;

public class LogisticRegression {

    private double[] weights;
    private double lr = 0.001;
    private int epochs = 500;

    public LogisticRegression(int n) {
        weights = new double[n + 1];
    }

    private double sigmoid(double z) {
        return 1.0 / (1.0 + Math.exp(-z));
    }

    public double predictProb(double[] x) {
        double z = weights[0];
        for (int i = 0; i < x.length; i++) {
            z += weights[i + 1] * x[i];
        }
        return sigmoid(z);
    }

    public int predict(double[] x) {
        return predictProb(x) >= 0.5 ? 1 : 0;
    }

    public void train(double[][] X, int[] y) {
        for (int e = 0; e < epochs; e++) {
            for (int i = 0; i < X.length; i++) {

                double pred = predictProb(X[i]);
                double error = y[i] - pred;

                weights[0] += lr * error;

                for (int j = 0; j < X[i].length; j++) {
                    weights[j + 1] += lr * error * X[i][j];
                }
            }
        }
    }
}