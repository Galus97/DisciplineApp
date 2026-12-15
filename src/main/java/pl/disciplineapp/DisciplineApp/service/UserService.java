package pl.disciplineapp.DisciplineApp.service;

import pl.disciplineapp.DisciplineApp.dto.request.UserRequest;
import pl.disciplineapp.DisciplineApp.dto.response.UserResponse;
import pl.disciplineapp.DisciplineApp.model.User;

public interface UserService {
    UserResponse getUserResponse(Long userId);

    void deleteUser(Long userId);

    UserResponse updateUser(UserRequest userRequest);

    User getUserOrThrowIfNotExist(Long userId);
}
