package portal;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) throws IOException {
        List<String> lines = readLines("/measures");
        Map<ZoneState, Integer> counts = PortalDetector.countStates(lines);

        String report = counts.entrySet().stream()
                .map(entry -> entry.getKey().label() + ": " + entry.getValue())
                .collect(Collectors.joining("\n"));

        LOGGER.log(Level.INFO, "\n{0}", report);
    }

    private static List<String> readLines(String filePath) throws IOException {
        try (InputStream stream = Main.class.getResourceAsStream(filePath)) {
            if (stream == null) {
                throw new IllegalStateException("File not found: " + filePath);
            }
            String content = new String(stream.readAllBytes(), StandardCharsets.UTF_8);
            return content.lines().toList();
        }
    }
}
