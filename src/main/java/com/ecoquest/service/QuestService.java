package com.ecoquest.service;

import com.ecoquest.domain.*;
import com.ecoquest.pattern.factory.BadgeFactory;
import com.ecoquest.pattern.observer.ConsoleNotificationObserver;
import com.ecoquest.pattern.observer.QuestObserver;
import com.ecoquest.pattern.observer.QuestSubject;
import com.ecoquest.pattern.state.*;
import com.ecoquest.pattern.strategy.DifficultyBasedScoring;
import com.ecoquest.pattern.strategy.ScoringStrategy;
import com.ecoquest.repository.ParticipationRepository;
import com.ecoquest.repository.QuestRepository;
import com.ecoquest.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestService implements QuestSubject {

    @Autowired
    private QuestRepository questRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ParticipationRepository participationRepository;

    @Autowired
    private ConsoleNotificationObserver consoleObserver;

    private List<QuestObserver> observers = new ArrayList<>();
    private ScoringStrategy scoringStrategy = new DifficultyBasedScoring();

    @PostConstruct
    public void init() {
        addObserver(consoleObserver);
    }

    public Quest createQuest(Quest quest) {
        return questRepository.save(quest);
    }

    public List<Quest> getAllQuests() {
        return questRepository.findAll();
    }

    @Transactional
    public Participation joinQuest(Long userId, Long questId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Quest quest = questRepository.findById(questId).orElseThrow(() -> new RuntimeException("Quest not found"));

        Participation participation = new Participation();
        participation.setUser(user);
        participation.setQuest(quest);
        participation.setStatus(QuestStatus.JOINED);
        
        // Notify
        notifyObservers("User " + user.getUsername() + " joined quest " + quest.getTitle());

        return participationRepository.save(participation);
    }

    @Transactional
    public Participation progressQuest(Long participationId) {
        Participation p = participationRepository.findById(participationId).orElseThrow();
        QuestState currentState = getState(p.getStatus());
        
        currentState.next(p); // Transitions state
        p = participationRepository.save(p);
        
        notifyObservers("Quest progress updated to " + p.getStatus() + " for participation " + participationId);
        return p;
    }

    @Transactional
    public Participation verifyQuest(Long participationId) {
        Participation p = participationRepository.findById(participationId).orElseThrow();
        
        if (p.getStatus() != QuestStatus.COMPLETED) {
            throw new RuntimeException("Quest must be COMPLETED before verification.");
        }

        // Logic using State Pattern
        QuestState currentState = getState(p.getStatus());
        currentState.next(p); // Should become VERIFIED
        
        // Logic using Strategy Pattern
        int points = scoringStrategy.calculateScore(p.getQuest().getImpactScore(), p.getQuest().getDifficultyLevel());
        User user = p.getUser();
        user.setPoints(user.getPoints() + points);
        
        // Logic using Factory Pattern
        String badge = BadgeFactory.createBadge(user.getPoints());
        if (!user.getBadges().contains(badge)) {
            user.getBadges().add(badge);
            notifyObservers("User " + user.getUsername() + " earned badge: " + badge);
        }

        userRepository.save(user);
        
        notifyObservers("Quest verified! User " + user.getUsername() + " earned " + points + " points.");
        
        return participationRepository.save(p);
    }

    private QuestState getState(QuestStatus status) {
        switch (status) {
            case JOINED: return new JoinedState();
            case IN_PROGRESS: return new InProgressState();
            case COMPLETED: return new CompletedState();
            case VERIFIED: return new VerifiedState();
            default: return new JoinedState();
        }
    }

    // Observer methods
    @Override
    public void addObserver(QuestObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(QuestObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (QuestObserver observer : observers) {
            observer.update(message);
        }
    }
}
