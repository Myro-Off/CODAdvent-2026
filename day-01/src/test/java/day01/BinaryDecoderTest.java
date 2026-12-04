package day01;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BinaryDecoderTest {

    @Test
    void decodeAscii() {
        String binary = "01000010 01101111 01101110 01101010 01101111 01110101 01110010";
        assertEquals("Bonjour", BinaryDecoder.decode(binary));
    }

    @Test
    void decodeUtf8() {
        String binary = "01001110 01101111 11000011 10101011 01101100";
        assertEquals("Noël", BinaryDecoder.decode(binary));
    }

    @Test
    void decodeEmpty() {
        assertEquals("", BinaryDecoder.decode(""));
    }

    @Test
    void decodeInvalidLength() {
        assertThrows(IllegalArgumentException.class, () -> BinaryDecoder.decode("0101"));
    }

    @Test
    void decodeInvalidCharacter() {
        assertThrows(IllegalArgumentException.class, () -> BinaryDecoder.decode("01010102"));
    }

    @Test
    void decodeNull() {
        assertThrows(IllegalArgumentException.class, () -> BinaryDecoder.decode(null));
    }
}
