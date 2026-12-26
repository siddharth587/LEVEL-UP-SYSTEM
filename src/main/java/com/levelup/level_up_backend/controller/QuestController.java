package com.levelup.level_up_backend.controller;

import com.levelup.level_up_backend.dto.CreateQuestRequest;
import com.levelup.level_up_backend.dto.QuestResponse;
import com.levelup.level_up_backend.dto.UpdateQuestRequest;
import com.levelup.level_up_backend.service.QuestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class QuestController {
    private final QuestService questService;

    @PostMapping("/goals/{goalId}/quests")
    @ResponseStatus(HttpStatus.CREATED)
    public QuestResponse createQuest(@Valid @RequestBody CreateQuestRequest request, @PathVariable Long goalId){
        return questService.createQuest(goalId,request);
    }

    @GetMapping("/goals/{goalId}/quests")
    @ResponseStatus(HttpStatus.OK)
    public List<QuestResponse> getQuests(@PathVariable Long goalId){
     return questService.getQuestsByGoal(goalId);
    }
    @GetMapping("/quests/{questId}")
    @ResponseStatus(HttpStatus.OK)
    public  QuestResponse getQuestById(@PathVariable Long questId){
        return questService.getQuestById(questId);
    }
    @PutMapping("/quests/{questId}")
    @ResponseStatus(HttpStatus.OK)
    public QuestResponse updateQuest(@PathVariable Long questId ,@Valid @RequestBody UpdateQuestRequest request){
        return questService.updateQuest(questId,request);
    }
}
