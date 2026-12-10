package portal;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public final class PortalDetector {

    private static final int REVEIL_MAX_DELTA = 10;
    private static final int DANGER_DROP_THRESHOLD = 6;

    private PortalDetector() {
    }

    public static ZoneState detectState(int first, int second, int third) {
        if (first == second && second == third) {
            return first <= 0 ? ZoneState.DORMANT : ZoneState.STABLE;
        }
        if (first < second && second < third) {
            int delta = third - first;
            return delta <= REVEIL_MAX_DELTA ? ZoneState.REVEIL : ZoneState.OUVERTURE;
        }
        if (first > 0 && third <= first - DANGER_DROP_THRESHOLD) {
            return ZoneState.DANGER;
        }
        return ZoneState.STABLE;
    }

    public static ZoneState parseAndDetect(String line) {
        String[] parts = line.trim().split("\\s+");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Expected 3 temperatures: " + line);
        }
        int first = Integer.parseInt(parts[0]);
        int second = Integer.parseInt(parts[1]);
        int third = Integer.parseInt(parts[2]);
        return detectState(first, second, third);
    }

    public static Map<ZoneState, Integer> countStates(List<String> lines) {
        Map<ZoneState, Integer> counts = new EnumMap<>(ZoneState.class);
        for (ZoneState state : ZoneState.values()) {
            counts.put(state, 0);
        }
        for (String line : lines) {
            if (!line.isBlank()) {
                ZoneState state = parseAndDetect(line);
                counts.put(state, counts.get(state) + 1);
            }
        }
        return counts;
    }
}
