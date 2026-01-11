package me.shivamcode.novachat;

import com.vader.sentiment.analyzer.SentimentAnalyzer;
import com.vader.sentiment.analyzer.SentimentPolarities;

public class SentimentService {

    public static SentimentResult sentiment(String text) {
        SentimentPolarities polarities = SentimentAnalyzer.getScoresFor(text);
        double compound = polarities.getCompoundPolarity();
        String label = compound > 0.05 ? "POSITIVE" : compound < -0.05 ? "NEGATIVE" : "NEUTRAL";
        return new SentimentResult(label, compound);
    }

    public static class SentimentResult {
        public final String label;
        public final double score;

        public SentimentResult(String label, double score) {
            this.label = label;
            this.score = score;
        }

        @Override
        public String toString() {
            return String.format("Sentiment: %s (%.2f)", label, score);
        }
    }
}
