package com.ecoquest.pattern.strategy;

public class DifficultyBasedScoring implements ScoringStrategy {
    @Override
    public int calculateScore(int baseScore, int difficulty) {
        // Difficulty 1-5
        return baseScore * difficulty;
    }
}
