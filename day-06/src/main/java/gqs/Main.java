package gqs;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    @SuppressWarnings("java:S1172")
    public static void main(String[] args) throws IOException {
        List<String> lines = readLines("/gqs.txt");
        GqsAnalyzer.GqsResult result = GqsAnalyzer.analyze(lines);

        StringBuilder message = new StringBuilder();
        message.append(String.format(Locale.US, "✅ Moyenne des GQS valides : %.2f%n%n", result.average()));
        message.append(result.invalidLines().size()).append(" lignes à corriger :\n");
        for (GqsAnalyzer.InvalidLine invalid : result.invalidLines()) {
            message.append("    Ligne ")
                    .append(invalid.lineNumber())
                    .append(" : ")
                    .append(invalid.content())
                    .append('\n');
        }

        LOGGER.log(Level.INFO, "{0}", message);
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
