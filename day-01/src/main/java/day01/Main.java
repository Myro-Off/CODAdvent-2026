package day01;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    @SuppressWarnings("java:S1172")
    public static void main(String[] args) throws IOException {
        String encodedMessage = readMessageFile("/message");
        String decodedMessage = BinaryDecoder.decode(encodedMessage);

        LOGGER.log(Level.INFO, "=== Message encodé ===\n{0}", encodedMessage);
        LOGGER.log(Level.INFO, "=== Message décodé ===\n{0}", decodedMessage);
    }

    private static String readMessageFile(String filePath) throws IOException {
        try (InputStream inputStream = Main.class.getResourceAsStream(filePath)) {
            if (inputStream == null) {
                throw new IllegalStateException("File not found: " + filePath);
            }
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
