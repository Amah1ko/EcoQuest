package com.ecoquest.pattern.state;

import com.ecoquest.domain.Participation;
import com.ecoquest.domain.QuestStatus;

public class JoinedState implements QuestState {

    @Override
    public void next(Participation participation) {
        participation.setStatus(QuestStatus.IN_PROGRESS);
    }

    @Override
    public void prev(Participation participation) {
        System.out.println("The quest is in its root state.");
    }

    @Override
    public void printStatus() {
        System.out.println("Quest joined.");
    }
}
