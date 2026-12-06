package gqs;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class GqsAnalyzerTest {

    @Test
    void rejectsInvalidGqsSymbol() {
        assertThatThrownBy(() -> Parser.toDecimal("*❄🧝"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rejectsEmptyInput() {
        assertThatThrownBy(() -> Parser.toDecimal(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void computesAverageAndIsolatesInvalidLines() {
        List<String> lines = List.of("✦*0❄", "abc", "✦**", "*❄🧝");

        GqsAnalyzer.GqsResult result = GqsAnalyzer.analyze(lines);

        assertThat(result.average()).isEqualTo(165.0);
        assertThat(result.invalidLines()).containsExactly(
                new GqsAnalyzer.InvalidLine(2, "abc"),
                new GqsAnalyzer.InvalidLine(4, "*❄🧝")
        );
    }
}
