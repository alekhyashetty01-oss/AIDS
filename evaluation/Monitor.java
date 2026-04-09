package evaluation;

import java.util.LinkedList;

public class Monitor {

    private LinkedList<Integer> window = new LinkedList<>();
    private int windowSize = 5;

    public void addResult(int correct) {
        window.add(correct);
        if (window.size() > windowSize) {
            window.removeFirst();
        }
    }

    public double getAccuracy() {
        int sum = 0;
        for (int val : window) sum += val;
        return (double) sum / window.size();
    }
}