package gifts;

public final class WeightCalculator {

    private WeightCalculator() {
    }

    public static double averageWeight(int[] weights) {
        if (weights == null || weights.length == 0) {
            return 0.0;
        }

        int sum = 0;
        for (int weight : weights) {
            sum += weight;
        }
        return (double) sum / weights.length;
    }
}
