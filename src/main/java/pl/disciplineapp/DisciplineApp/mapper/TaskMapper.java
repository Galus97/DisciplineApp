package pl.disciplineapp.DisciplineApp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pl.disciplineapp.DisciplineApp.configuration.MapperConfig;
import pl.disciplineapp.DisciplineApp.dto.request.TaskRequest;
import pl.disciplineapp.DisciplineApp.dto.response.TaskResponse;
import pl.disciplineapp.DisciplineApp.model.Task;
import pl.disciplineapp.DisciplineApp.model.User;

@Mapper(config = MapperConfig.class)
public interface TaskMapper {
    TaskResponse toTaskResponse(Task task);

    @Mapping(target = "taskId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    Task toTaskModel(TaskRequest taskRequest, User user);
}
