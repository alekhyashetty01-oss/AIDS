package main;

import preprocessing.FeatureEngineer;
import model.LogisticRegression;

public class ADISSystem {

    public static void main(String[] args) {

        FeatureEngineer fe = new FeatureEngineer();
        FeatureEngineer.Dataset data = fe.loadData("data/student.csv");

        double[][] X = data.X;
        int[] y = data.y;

        if (X.length == 0) {
            System.out.println(" No data loaded! Check CSV format.");
            return;
        }

        LogisticRegression model = new LogisticRegression(X[0].length);
        model.train(X, y);

        System.out.println(" Training Completed!\n");

        for (int i = 0; i < 10 && i < X.length; i++) {
            double prob = model.predictProb(X[i]);
            int pred = model.predict(X[i]);

           System.out.println("Student " + i +
        " -> Prediction: " + pred +
        " Confidence: " + prob);
        }
    }
}
