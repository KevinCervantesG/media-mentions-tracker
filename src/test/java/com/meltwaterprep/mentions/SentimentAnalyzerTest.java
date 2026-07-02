package com.meltwaterprep.mentions;

import static org.assertj.core.api.Assertions.assertThat;

import com.meltwaterprep.mentions.service.SentimentAnalyzer;
import org.junit.jupiter.api.Test;

/** Pure unit test — no Spring context, no infrastructure. */
class SentimentAnalyzerTest {

    private final SentimentAnalyzer analyzer = new SentimentAnalyzer();

    @Test
    void detectsPositive() {
        assertThat(analyzer.analyze("I love this, it is great and amazing")).isEqualTo("POSITIVE");
    }

    @Test
    void detectsNegative() {
        assertThat(analyzer.analyze("This is terrible and the worst")).isEqualTo("NEGATIVE");
    }

    @Test
    void detectsNeutral() {
        assertThat(analyzer.analyze("The product was released today")).isEqualTo("NEUTRAL");
    }

    @Test
    void handlesBlank() {
        assertThat(analyzer.analyze("  ")).isEqualTo("NEUTRAL");
    }

    @Test
    void balancedScoreIsNeutral() {
        assertThat(analyzer.analyze("great but also terrible")).isEqualTo("NEUTRAL");
    }
}
