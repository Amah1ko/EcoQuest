package com.ecoquest.pattern.state;

import com.ecoquest.domain.Participation;
import com.ecoquest.domain.QuestStatus;

public class InProgressState implements QuestState {

    @Override
    public void next(Participation participation) {
        participation.setStatus(QuestStatus.COMPLETED);
    }

    @Override
    public void prev(Participation participation) {
        participation.setStatus(QuestStatus.JOINED);
    }

    @Override
    public void printStatus() {
        System.out.println("Quest is in progress.");
    }
}
