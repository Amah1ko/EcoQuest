package com.ecoquest.pattern.state;

import com.ecoquest.domain.Participation;
import com.ecoquest.domain.QuestStatus;

public class VerifiedState implements QuestState {

    @Override
    public void next(Participation participation) {
        System.out.println("Quest is already verified.");
    }

    @Override
    public void prev(Participation participation) {
        participation.setStatus(QuestStatus.COMPLETED);
    }

    @Override
    public void printStatus() {
        System.out.println("Quest verified and closed.");
    }
}
