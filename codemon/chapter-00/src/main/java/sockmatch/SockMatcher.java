package sockmatch;

import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.ToIntFunction;

public final class SockMatcher {

    private static final int PERFECT_MATCH_SCORE = 100;

    private static final List<CompatibilityRule> RULES = List.of(
            exactMatch(Sock::pattern, 25),
            exactMatch(Sock::color, 20),
            exactMatch(Sock::material, 20),
            numericProximity(Sock::size, 20, 4),
            numericProximity(Sock::warmth, 15, 3)
    );

    private SockMatcher() {
    }

    public static boolean isPair(Sock a, Sock b) {
        if (a == null || b == null) {
            return false;
        }
        return computeCompatibilityScore(a, b) == PERFECT_MATCH_SCORE;
    }

    private static int computeCompatibilityScore(Sock a, Sock b) {
        int score = 0;
        for (CompatibilityRule rule : RULES) {
            score += rule.score(a, b);
        }
        return score;
    }

    private static CompatibilityRule exactMatch(Function<Sock, String> field, int weight) {
        return (a, b) -> Objects.equals(field.apply(a), field.apply(b)) ? weight : 0;
    }

    private static CompatibilityRule numericProximity(ToIntFunction<Sock> field, int weight, int penaltyPerPoint) {
        return (a, b) -> {
            int difference = Math.abs(field.applyAsInt(a) - field.applyAsInt(b));
            return Math.max(0, weight - difference * penaltyPerPoint);
        };
    }

    @FunctionalInterface
    private interface CompatibilityRule {
        int score(Sock a, Sock b);
    }
}
