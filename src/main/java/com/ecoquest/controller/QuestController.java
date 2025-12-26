package com.ecoquest.controller;

import com.ecoquest.domain.Quest;
import com.ecoquest.domain.Participation;
import com.ecoquest.service.QuestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/quests")
public class QuestController {

    @Autowired
    private QuestService questService;

    @PostMapping
    public Quest createQuest(@RequestBody Quest quest) {
        return questService.createQuest(quest);
    }

    @GetMapping
    public List<Quest> getAllQuests() {
        return questService.getAllQuests();
    }

    @PostMapping("/{questId}/join")
    public Participation joinQuest(@PathVariable Long questId, @RequestParam Long userId) {
        return questService.joinQuest(userId, questId);
    }
}
