package pl.disciplineapp.DisciplineApp.service;

import org.springframework.data.domain.Pageable;
import pl.disciplineapp.DisciplineApp.dto.request.TaskRequest;
import pl.disciplineapp.DisciplineApp.dto.response.TaskResponse;
import pl.disciplineapp.DisciplineApp.model.User;

import java.util.List;

public interface TaskService {
    TaskResponse getTaskResponse(Long taskId, User user);

    TaskResponse saveTask(TaskRequest taskRequest, User user);

    void deleteTask(Long taskId, User user);

    TaskResponse updateTask(TaskRequest taskRequest, User user);

    List<TaskResponse> getAllTask(User user, Pageable pageable);

    List<TaskResponse> getTasksBetweenDates(User user, String from, String to, Pageable pageable);
}
