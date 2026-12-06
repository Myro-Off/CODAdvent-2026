package gqs;

import java.util.Map;

public final class Parser {

    private static final Map<Character, Integer> SYMBOLS = Map.of(
            '☃', -2,
            '❄', -1,
            '0', 0,
            '*', 1,
            '✦', 2
    );

    private Parser() {
    }

    public static int toDecimal(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("Empty GQS value");
        }

        int result = 0;
        for (int i = 0; i < input.length(); i++) {
            Integer digit = SYMBOLS.get(input.charAt(i));
            if (digit == null) {
                throw new IllegalArgumentException("Unknown symbol in: " + input);
            }
            result = result * 5 + digit;
        }
        return result;
    }
}
