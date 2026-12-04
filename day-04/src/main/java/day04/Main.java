package day04;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    @SuppressWarnings("java:S1172")
    public static void main(String[] args) {
        List<String> sequence = BellRhythm.generateSequence(10);
        String output = String.join("\n", sequence);
        LOGGER.log(Level.INFO, "Séquence pour n = 10 :\n{0}", output);
    }
}
