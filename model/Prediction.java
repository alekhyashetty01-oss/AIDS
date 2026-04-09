package model;

public class Prediction {
    public int label;
    public double confidence;

    public Prediction(int label, double confidence) {
        this.label = label;
        this.confidence = confidence;
    }
}