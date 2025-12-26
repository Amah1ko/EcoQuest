package com.ecoquest.pattern.observer;

public interface QuestSubject {
    void addObserver(QuestObserver observer);
    void removeObserver(QuestObserver observer);
    void notifyObservers(String message);
}
