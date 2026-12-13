package pl.disciplineapp.DisciplineApp.service;

import pl.disciplineapp.DisciplineApp.dto.request.TaskRequest;
import pl.disciplineapp.DisciplineApp.dto.response.TaskResponse;
import pl.disciplineapp.DisciplineApp.model.Task;
import pl.disciplineapp.DisciplineApp.model.User;

public interface TaskService {
    TaskResponse getTaskResponse(Long taskId, User user);

    TaskResponse saveTask(TaskRequest taskRequest, User user);

    void deleteTask(Long taskId, User user);

    TaskResponse updateTask(TaskRequest taskRequest, User user);

    Task getTaskOrThrowIfNotExist(Long taskId, User user);
}
