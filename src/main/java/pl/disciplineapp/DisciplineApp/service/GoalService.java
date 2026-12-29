package pl.disciplineapp.DisciplineApp.service;

import pl.disciplineapp.DisciplineApp.dto.request.GoalRequest;
import pl.disciplineapp.DisciplineApp.dto.response.GoalResponse;
import pl.disciplineapp.DisciplineApp.model.User;

public interface GoalService {
    GoalResponse saveGoal(GoalRequest goalRequest, User user);

    GoalResponse getGoal(Long goalId, User user);
}
