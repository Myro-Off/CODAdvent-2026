package day04;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BellRhythmTest {

    @Test
    void singleBellSounds() {
        assertEquals("DING", BellRhythm.soundForBell(1, 0));
        assertEquals("DING-DONG", BellRhythm.soundForBell(2, 1));
        assertEquals("DING-DONG-CLANG", BellRhythm.soundForBell(4, 3));
    }

    @Test
    void sequenceForTenBells() {
        List<String> expected = List.of(
                "DING",
                "DING-DONG",
                "DING",
                "DING-DONG-CLANG",
                "DING",
                "DING-DONG",
                "DING",
                "DING-DONG-CLANG",
                "DING",
                "DING-DONG"
        );
        assertEquals(expected, BellRhythm.generateSequence(10));
    }

    @Test
    void invalidCount() {
        assertThrows(IllegalArgumentException.class, () -> BellRhythm.generateSequence(0));
    }

    @Test
    void matchesReferenceRecording() throws IOException {
        List<String> expected = readReferenceLines();
        List<String> actual = BellRhythm.generateSequence(expected.size());

        assertEquals(10_000, actual.size());
        assertEquals(expected, actual);
    }

    private static List<String> readReferenceLines() throws IOException {
        try (InputStream stream = BellRhythmTest.class.getResourceAsStream("/clochettes")) {
            if (stream == null) {
                throw new IllegalStateException("Reference file not found");
            }
            String content = new String(stream.readAllBytes(), StandardCharsets.UTF_8);
            return Arrays.asList(content.split("\\R"));
        }
    }
}
