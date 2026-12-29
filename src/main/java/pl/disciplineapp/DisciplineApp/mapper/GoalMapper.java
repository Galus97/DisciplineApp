package pl.disciplineapp.DisciplineApp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pl.disciplineapp.DisciplineApp.configuration.MapperConfig;
import pl.disciplineapp.DisciplineApp.dto.request.GoalRequest;
import pl.disciplineapp.DisciplineApp.dto.response.GoalResponse;
import pl.disciplineapp.DisciplineApp.model.Goal;
import pl.disciplineapp.DisciplineApp.model.User;

@Mapper(config = MapperConfig.class)
public interface GoalMapper {

    GoalResponse toGoalResponse(Goal goal);

    @Mapping(target = "goalId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Goal toGoalModel(GoalRequest goalRequest, User user);
}
