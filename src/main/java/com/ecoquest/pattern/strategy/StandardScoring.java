package com.ecoquest.pattern.strategy;

public class StandardScoring implements ScoringStrategy {
    @Override
    public int calculateScore(int baseScore, int difficulty) {
        return baseScore;
    }
}
