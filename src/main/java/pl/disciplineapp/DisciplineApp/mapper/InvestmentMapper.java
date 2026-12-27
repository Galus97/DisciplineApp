package pl.disciplineapp.DisciplineApp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pl.disciplineapp.DisciplineApp.configuration.MapperConfig;
import pl.disciplineapp.DisciplineApp.dto.request.InvestmentRequest;
import pl.disciplineapp.DisciplineApp.dto.response.InvestmentResponse;
import pl.disciplineapp.DisciplineApp.model.Investment;
import pl.disciplineapp.DisciplineApp.model.User;

@Mapper(config = MapperConfig.class)
public interface InvestmentMapper {

    InvestmentResponse toInvestmentResponse(Investment investment);

    @Mapping(target = "investmentId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Investment toInvestmentModel(InvestmentRequest investmentRequest, User user);
}
