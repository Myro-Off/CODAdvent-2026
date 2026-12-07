package workshop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WorkshopTest {
    private static final String TIKO = "Tiko";
    private static final String LUMA = "Luma";
    private static final String BRUM = "Brum";

    private Workshop workshop;

    @BeforeEach
    void setUp() {
        this.workshop = new Workshop();
    }

    @Test
    void timelineShouldContainAllBusinessEvents() {
        workshop.login(TIKO);
        workshop.assemble(TIKO, 1, "train");
        workshop.login(LUMA);
        workshop.packageToys(LUMA, 3, "poupées");
        workshop.login(BRUM);
        workshop.repair(BRUM, "traîneau");
        workshop.logout(TIKO);

        assertEquals(7, workshop.events().size());
    }

    @Test
    void timelineShouldBeReadableForHumans() {
        workshop.login(TIKO);
        workshop.assemble(TIKO, 1, "train");
        workshop.logout(TIKO);

        var lines = workshop.events()
                .stream()
                .map(Object::toString)
                .toList();

        assertTrue(lines.get(0).contains("Tiko s’est connecté"));
        assertTrue(lines.get(1).contains("Tiko a assemblé 1 train"));
        assertTrue(lines.get(2).contains("Tiko s’est déconnecté"));
    }

    @Test
    void timelineShouldBeChronological() {
        workshop.login(LUMA);
        workshop.repair(BRUM, "traîneau");
        workshop.login(TIKO);
        workshop.assemble(TIKO, 1, "train");
        workshop.logout(TIKO);

        var events = workshop.events();
        for (int i = 1; i < events.size(); i++) {
            var previous = events.get(i - 1).timestamp();
            var current = events.get(i).timestamp();
            assertFalse(current.isBefore(previous));
        }
    }

    @Test
    void shouldUseInjectedClockForEventTimestamps() {
        Clock fixedClock = Clock.fixed(Instant.parse("2026-12-07T07:45:37Z"), ZoneOffset.UTC);
        var timedWorkshop = new Workshop(fixedClock);

        timedWorkshop.login(TIKO);

        assertEquals(LocalDateTime.of(2026, 12, 7, 7, 45, 37), timedWorkshop.events().get(0).timestamp());
    }
}
