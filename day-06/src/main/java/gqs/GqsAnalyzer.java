package gqs;

import java.util.ArrayList;
import java.util.List;

public final class GqsAnalyzer {

    private GqsAnalyzer() {
    }

    public static GqsResult analyze(List<String> lines) {
        long sum = 0;
        int validCount = 0;
        List<InvalidLine> invalidLines = new ArrayList<>();

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            try {
                sum += Parser.toDecimal(line);
                validCount++;
            } catch (IllegalArgumentException _) {
                invalidLines.add(new InvalidLine(i + 1, line));
            }
        }

        double average = validCount == 0 ? 0.0 : (double) sum / validCount;
        return new GqsResult(average, invalidLines);
    }

    public record InvalidLine(int lineNumber, String content) {
    }

    public record GqsResult(double average, List<InvalidLine> invalidLines) {
    }
}
