package portal;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) throws IOException {
        List<String> lines = readLines("/measures");
        Map<ZoneState, Integer> counts = PortalDetector.countStates(lines);

        StringBuilder report = new StringBuilder();
        for (Map.Entry<ZoneState, Integer> entry : counts.entrySet()) {
            report.append(entry.getKey().label())
                    .append(": ")
                    .append(entry.getValue())
                    .append('\n');
        }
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
