package pl.disciplineapp.DisciplineApp.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.disciplineapp.DisciplineApp.component.ErrorMessages;
import pl.disciplineapp.DisciplineApp.dto.request.GoalRequest;
import pl.disciplineapp.DisciplineApp.dto.response.GoalResponse;
import pl.disciplineapp.DisciplineApp.exception.GoalNotFoundException;
import pl.disciplineapp.DisciplineApp.mapper.GoalMapper;
import pl.disciplineapp.DisciplineApp.model.Goal;
import pl.disciplineapp.DisciplineApp.model.User;
import pl.disciplineapp.DisciplineApp.repository.GoalRepository;
import pl.disciplineapp.DisciplineApp.util.ServiceValidator;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GoalServiceImpl implements GoalService {
    private final GoalRepository goalRepository;
    private final GoalMapper goalMapper;
    private final ServiceValidator serviceValidator;


    @Override
    @Transactional(readOnly = true)
    public GoalResponse getGoal(Long goalId, User user) {
        serviceValidator.throwIfIdIsNotValid(goalId, ErrorMessages.INVALID_GOAL_ID);
        return goalMapper.toGoalResponse(getGoalOrThrow(goalId, user));
    }

    @Transactional
    @Override
    public GoalResponse saveGoal(GoalRequest goalRequest, User user) {
        serviceValidator.throwIfRequestIsNull(goalRequest, ErrorMessages.GOAL_REQUEST_IS_NULL);
        Goal savedGoal = goalRepository.save(goalMapper.toGoalModel(goalRequest, user));
        return goalMapper.toGoalResponse(savedGoal);
    }

    private Goal getGoalOrThrow(Long goalId, User user) {
        return goalRepository.findByGoalIdAndUser(goalId, user)
                .orElseThrow(() -> new GoalNotFoundException(ErrorMessages.GOAL_NOT_FOUND));
    }
}
