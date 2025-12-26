package com.ecoquest.controller;

import com.ecoquest.domain.Participation;
import com.ecoquest.service.QuestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/participations")
public class ParticipationController {

    @Autowired
    private QuestService questService;

    @PostMapping("/{id}/progress")
    public Participation progressQuest(@PathVariable Long id) {
        return questService.progressQuest(id);
    }

    @PostMapping("/{id}/verify")
    public Participation verifyQuest(@PathVariable Long id) {
        return questService.verifyQuest(id);
    }
}
