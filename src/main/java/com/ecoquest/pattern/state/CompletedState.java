package com.ecoquest.pattern.state;

import com.ecoquest.domain.Participation;
import com.ecoquest.domain.QuestStatus;

public class CompletedState implements QuestState {

    @Override
    public void next(Participation participation) {
        participation.setStatus(QuestStatus.VERIFIED);
    }

    @Override
    public void prev(Participation participation) {
        participation.setStatus(QuestStatus.IN_PROGRESS);
    }

    @Override
    public void printStatus() {
        System.out.println("Quest completed. Waiting for verification.");
    }
}
