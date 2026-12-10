package portal;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PortalDetectorTest {

    @Test
    void detectConstantStates() {
        assertEquals(ZoneState.DORMANT, PortalDetector.detectState(-12, -12, -12));
        assertEquals(ZoneState.DORMANT, PortalDetector.detectState(0, 0, 0));
        assertEquals(ZoneState.STABLE, PortalDetector.detectState(6, 6, 6));
    }

    @Test
    void detectGrowthStates() {
        assertEquals(ZoneState.REVEIL, PortalDetector.detectState(-12, -8, -4));
        assertEquals(ZoneState.REVEIL, PortalDetector.detectState(-4, 0, 6));
        assertEquals(ZoneState.OUVERTURE, PortalDetector.detectState(-4, 0, 8));
    }

    @Test
    void detectDangerAndDefaultStates() {
        assertEquals(ZoneState.DANGER, PortalDetector.detectState(6, 0, -6));
        assertEquals(ZoneState.STABLE, PortalDetector.detectState(4, 2, 0));
        assertEquals(ZoneState.STABLE, PortalDetector.detectState(8, 2, 10));
    }

    @Test
    void countStatesFromExample() {
        List<String> lines = List.of(
                "-12 -12 -12",
                "-12 -8 -4",
                "-4 0 6",
                "6 6 6",
                "6 0 -6",
                "0 0 0",
                "-6 -6 -6",
                "-8 -4 0",
                "4 2 0",
                "-2 4 10"
        );

        Map<ZoneState, Integer> counts = PortalDetector.countStates(lines);

        assertEquals(1, counts.get(ZoneState.DANGER));
        assertEquals(3, counts.get(ZoneState.DORMANT));
        assertEquals(1, counts.get(ZoneState.OUVERTURE));
        assertEquals(3, counts.get(ZoneState.REVEIL));
        assertEquals(2, counts.get(ZoneState.STABLE));
    }
}
