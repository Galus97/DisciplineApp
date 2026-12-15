package pl.disciplineapp.DisciplineApp.service;

import pl.disciplineapp.DisciplineApp.dto.request.InvestmentRequest;
import pl.disciplineapp.DisciplineApp.dto.response.InvestmentResponse;
import pl.disciplineapp.DisciplineApp.model.User;

import java.util.List;

public interface InvestmentService {
    InvestmentResponse getInvestment(Long investmentId, User user);

    InvestmentResponse saveInvestment(InvestmentRequest investmentRequest, User user);

    InvestmentResponse updateInvestment(InvestmentRequest investmentRequest, User user);

    void deleteInvestment(Long investmentId, User user);

    List<InvestmentResponse> getAllInvestment(User user);

    List<InvestmentResponse> getInvestmentsBetweenDates(String from, String to, User user);
}
