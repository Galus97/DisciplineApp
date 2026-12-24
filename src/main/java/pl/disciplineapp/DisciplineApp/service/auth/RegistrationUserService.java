package pl.disciplineapp.DisciplineApp.service.auth;

import pl.disciplineapp.DisciplineApp.dto.request.UserRegistrationRequest;
import pl.disciplineapp.DisciplineApp.dto.response.UserResponse;
import pl.disciplineapp.DisciplineApp.exception.ValidationException;

public interface RegistrationUserService {

    UserResponse saveNewUser(UserRegistrationRequest userRequest) throws ValidationException;
}
