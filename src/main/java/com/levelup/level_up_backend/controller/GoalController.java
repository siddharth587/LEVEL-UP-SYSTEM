package com.levelup.level_up_backend.controller;

import com.levelup.level_up_backend.dto.CreateGoalRequest;
import com.levelup.level_up_backend.dto.GoalResponse;
import com.levelup.level_up_backend.dto.UpdateGoalRequest;
import com.levelup.level_up_backend.service.GoalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/goals")
@RequiredArgsConstructor
public class GoalController {
    private final GoalService goalService;
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GoalResponse createGoal(@Valid @RequestBody CreateGoalRequest request){
        return goalService.createGoal(request);
    }
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<GoalResponse> getGoals(){
     return goalService.getAllGoals();
    }

    @GetMapping("/{goalId}")
    @ResponseStatus(HttpStatus.OK)
    public GoalResponse getGoalById(@PathVariable Long goalId){
     return goalService.getGoalById(goalId);
    }
    @PutMapping("/{goalId}")
    @ResponseStatus(HttpStatus.OK)
    public GoalResponse updateGoalById(@PathVariable Long goalId, @Valid @RequestBody UpdateGoalRequest request){
       return goalService.updateGoal(goalId,request);
    }
    @DeleteMapping("/{goalId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGoal(@PathVariable Long goalId) {
        goalService.deleteGoal(goalId);
    }
}
