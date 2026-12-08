package gifts;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WeightCalculatorTest {

    @Test
    void averageForMultipleGifts() {
        int[] weights = {2, 5, 7, 10};
        assertEquals(6.0, WeightCalculator.averageWeight(weights));
    }

    @Test
    void averageForSingleGift() {
        int[] weights = {2};
        assertEquals(2.0, WeightCalculator.averageWeight(weights));
    }

    @Test
    void averageForEmptyLot() {
        int[] weights = {};
        assertEquals(0.0, WeightCalculator.averageWeight(weights));
    }

    @Test
    void averageWithDecimalResult() {
        int[] weights = {1, 2};
        assertEquals(1.5, WeightCalculator.averageWeight(weights));
    }
}
