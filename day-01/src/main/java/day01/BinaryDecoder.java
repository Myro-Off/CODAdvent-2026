package day01;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;

public final class BinaryDecoder {

    private static final int BITS_PER_BYTE = 8;
    private static final int BINARY_BASE = 2;

    private BinaryDecoder() {
    }

    public static String decode(String binaryMessage) {
        if (binaryMessage == null) {
            throw new IllegalArgumentException("Binary message must not be null");
        }
        if (binaryMessage.isBlank()) {
            return "";
        }

        ByteArrayOutputStream decodedBytes = new ByteArrayOutputStream();
        for (String binaryByte : binaryMessage.trim().split("\\s+")) {
            decodedBytes.write(binaryToByte(binaryByte));
        }
        return decodedBytes.toString(StandardCharsets.UTF_8);
    }

    private static int binaryToByte(String binaryByte) {
        if (binaryByte.length() != BITS_PER_BYTE) {
            throw new IllegalArgumentException("Invalid binary byte: " + binaryByte);
        }
        return Integer.parseInt(binaryByte, BINARY_BASE);
    }
}
