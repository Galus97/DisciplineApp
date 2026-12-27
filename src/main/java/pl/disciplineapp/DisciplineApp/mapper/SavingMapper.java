package pl.disciplineapp.DisciplineApp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pl.disciplineapp.DisciplineApp.configuration.MapperConfig;
import pl.disciplineapp.DisciplineApp.dto.request.SavingRequest;
import pl.disciplineapp.DisciplineApp.dto.response.SavingResponse;
import pl.disciplineapp.DisciplineApp.model.Saving;
import pl.disciplineapp.DisciplineApp.model.User;

@Mapper(config = MapperConfig.class)
public interface SavingMapper {

    SavingResponse toSavingResponse(Saving saving);

    @Mapping(target = "saving_id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Saving toSavingModel(SavingRequest savingRequest, User user);
}
