package bandit;

import java.util.Random;

public class ContextualBandit {

    private double epsilon = 0.2;
    private Random rand = new Random();

    public String chooseAction(double confidence, double accuracy) {

        if (rand.nextDouble() < epsilon) {
            return "explore";
        }

        if (confidence > 0.8 && accuracy > 0.7) {
            return "predict";
        } else if (confidence < 0.5) {
            return "abstain";
        } else {
            return "retrain";
        }
    }
}