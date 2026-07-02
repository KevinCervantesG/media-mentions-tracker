package com.meltwaterprep.mentions.service;

import java.util.Set;
import org.springframework.stereotype.Component;

/**
 * A deliberately simple, dependency-free sentiment classifier.
 *
 * <p>Real systems would call an ML model or NLP service here; keeping it as a small,
 * pure, easily-unit-tested component is intentional — it keeps the demo self-contained
 * and gives the test suite something deterministic to assert on.
 */
@Component
public class SentimentAnalyzer {

    private static final Set<String> POSITIVE =
            Set.of("great", "love", "excellent", "amazing", "good", "happy", "best");
    private static final Set<String> NEGATIVE =
            Set.of("bad", "hate", "terrible", "awful", "worst", "poor", "broken");

    public String analyze(String content) {
        if (content == null || content.isBlank()) {
            return "NEUTRAL";
        }
        String lower = content.toLowerCase();
        int score = 0;
        for (String word : lower.split("\\W+")) {
            if (POSITIVE.contains(word)) {
                score++;
            } else if (NEGATIVE.contains(word)) {
                score--;
            }
        }
        if (score > 0) {
            return "POSITIVE";
        }
        if (score < 0) {
            return "NEGATIVE";
        }
        return "NEUTRAL";
    }
}
