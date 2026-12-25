package pl.disciplineapp.DisciplineApp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import pl.disciplineapp.DisciplineApp.configuration.MapperConfig;
import pl.disciplineapp.DisciplineApp.dto.request.UserRegistrationRequest;
import pl.disciplineapp.DisciplineApp.dto.response.UserResponse;
import pl.disciplineapp.DisciplineApp.model.User;

import java.util.Optional;

@Mapper(config = MapperConfig.class)
public interface UserMapper {
    UserResponse toUserResponse(User user);

    @Mapping(target = "isDeleted", ignore = true)
    @Mapping(target = "userId", ignore = true)
    User toUserModel(UserRegistrationRequest request);

    @Named("userById")
    default User userById(Long userId) {
        return Optional.ofNullable(userId)
                .map(User::new)
                .orElse(null);
    }
}
