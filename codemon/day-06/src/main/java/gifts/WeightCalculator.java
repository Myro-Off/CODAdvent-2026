package gifts;

import java.util.Arrays;

public final class WeightCalculator {

    private WeightCalculator() {
    }

    public static double averageWeight(int[] weights) {
        if (weights == null) {
            return 0.0;
        }
        return Arrays.stream(weights)
                .average()
                .orElse(0.0);
    }
}
