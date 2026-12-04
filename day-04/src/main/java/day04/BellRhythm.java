package day04;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

public final class BellRhythm {

    private BellRhythm() {
    }

    public static List<String> generateSequence(int count) {
        if (count < 1) {
            throw new IllegalArgumentException("Count must be at least 1");
        }

        List<String> sounds = new ArrayList<>(count);
        int previousBell = 0;

        for (int bellNumber = 1; bellNumber <= count; bellNumber++) {
            sounds.add(soundForBell(bellNumber, previousBell));
            previousBell = bellNumber;
        }
        return sounds;
    }

    public static String soundForBell(int bellNumber, int previousBell) {
        StringJoiner sound = new StringJoiner("-");
        if (bellNumber > previousBell) {
            sound.add("DING");
        }
        if (bellNumber % 2 == 0) {
            sound.add("DONG");
        }
        if (bellNumber % 4 == 0) {
            sound.add("CLANG");
        }
        return sound.toString();
    }
}
