package pl.disciplineapp.DisciplineApp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pl.disciplineapp.DisciplineApp.configuration.MapperConfig;
import pl.disciplineapp.DisciplineApp.dto.request.ExpenseRequest;
import pl.disciplineapp.DisciplineApp.dto.response.ExpenseResponse;
import pl.disciplineapp.DisciplineApp.model.Expense;
import pl.disciplineapp.DisciplineApp.model.User;

@Mapper(config = MapperConfig.class)
public interface ExpenseMapper {

    ExpenseResponse toExpenseResponse(Expense expense);

    @Mapping(target = "expenseId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Expense toExpenseModel(ExpenseRequest expenseRequest, User user);
}
