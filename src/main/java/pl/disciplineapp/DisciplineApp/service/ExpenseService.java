package pl.disciplineapp.DisciplineApp.service;

import pl.disciplineapp.DisciplineApp.dto.request.ExpenseRequest;
import pl.disciplineapp.DisciplineApp.dto.response.ExpenseResponse;
import pl.disciplineapp.DisciplineApp.model.User;

import java.util.List;

public interface ExpenseService {
    ExpenseResponse getExpenseResponse(Long expenseId, User user);

    ExpenseResponse saveExpense(ExpenseRequest expenseRequest, User user);

    void deleteExpense(Long expenseId, User user);

    ExpenseResponse updateExpense(ExpenseRequest expenseRequest, User user);

    List<ExpenseResponse> getAllExpense(User user);

    List<ExpenseResponse> getExpensesBetweenDates(User user, String from, String to);
}
