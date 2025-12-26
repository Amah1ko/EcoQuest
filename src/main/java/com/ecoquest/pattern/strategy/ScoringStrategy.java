package com.ecoquest.pattern.strategy;

public interface ScoringStrategy {
    int calculateScore(int baseScore, int difficulty);
}
