package com.ecoquest.pattern.state;

import com.ecoquest.domain.Participation;

public interface QuestState {
    void next(Participation participation);
    void prev(Participation participation);
    void printStatus();
}
