package preprocessing;

import java.io.*;
import java.util.*;

public class FeatureEngineer {

    public static class Dataset {
        public double[][] X;
        public int[] y;

        public Dataset(double[][] X, int[] y) {
            this.X = X;
            this.y = y;
        }
    }

    public Dataset loadData(String filePath) {

        List<double[]> features = new ArrayList<>();
        List<Integer> labels = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line = br.readLine(); // skip header

            while ((line = br.readLine()) != null) {

                String[] v = line.split(";");

                // ✅ Remove quotes
                for (int i = 0; i < v.length; i++) {
                    v[i] = v[i].replace("\"", "").trim();
                }

                try {
                    int studytime = Integer.parseInt(v[13]);
                    int failures = Integer.parseInt(v[14]);
                    int absences = Integer.parseInt(v[29]);
                    int G1 = Integer.parseInt(v[30]);
                    int G2 = Integer.parseInt(v[31]);
                    int G3 = Integer.parseInt(v[32]);

                    double[] x = {studytime, failures, absences, G1, G2};

                    int label = (G3 >= 10) ? 1 : 0;

                    features.add(x);
                    labels.add(label);

                } catch (Exception e) {
                    // skip bad rows safely
                    continue;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        double[][] X = features.toArray(new double[0][]);
        int[] y = labels.stream().mapToInt(i -> i).toArray();

        return new Dataset(X, y);
    }
}