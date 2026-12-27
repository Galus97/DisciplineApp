package pl.disciplineapp.DisciplineApp.service;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.disciplineapp.DisciplineApp.component.ErrorMessages;
import pl.disciplineapp.DisciplineApp.component.MessageService;
import pl.disciplineapp.DisciplineApp.dto.request.InvestmentRequest;
import pl.disciplineapp.DisciplineApp.dto.response.InvestmentResponse;
import pl.disciplineapp.DisciplineApp.mapper.InvestmentMapper;
import pl.disciplineapp.DisciplineApp.model.Investment;
import pl.disciplineapp.DisciplineApp.exception.InvestmentNotFoundException;
import pl.disciplineapp.DisciplineApp.model.User;
import pl.disciplineapp.DisciplineApp.repository.InvestmentRepository;
import pl.disciplineapp.DisciplineApp.util.ServiceValidator;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InvestmentServiceImpl implements InvestmentService {
    private final InvestmentRepository investmentRepository;
    private final UserService userService;
    private final MessageService messageService;
    private final ServiceValidator serviceValidator;
    private final InvestmentMapper investmentMapper;

    @Transactional(readOnly = true)
    public InvestmentResponse getInvestment(Long investmentId, User user) {
        serviceValidator.throwIfIdIsNotValid(investmentId, ErrorMessages.INVALID_INVESTMENT_ID);

        return investmentMapper.toInvestmentResponse(getInvestmentOrThrowIfNotExist(investmentId, user));
    }

    @Transactional
    public InvestmentResponse saveInvestment(InvestmentRequest investmentRequest, User user) {
        serviceValidator.throwIfRequestIsNull(investmentRequest, ErrorMessages.INVESTMENT_REQUEST_IS_NULL);
        Investment investment = investmentRepository.save(investmentMapper.toInvestmentModel(investmentRequest, user));
        return investmentMapper.toInvestmentResponse(investment);
    }

    @Transactional
    public InvestmentResponse updateInvestment(InvestmentRequest investmentRequest, User user) {
        serviceValidator.throwIfRequestIsNull(investmentRequest, ErrorMessages.INVESTMENT_REQUEST_IS_NULL);
        serviceValidator.throwIfIdIsNotValid(investmentRequest.getInvestmentId(), ErrorMessages.INVALID_INVESTMENT_ID);

        Investment existingInvestment = getInvestmentOrThrowIfNotExist(investmentRequest.getInvestmentId(), user);
        existingInvestment.setInvestmentType(investmentRequest.getInvestmentType());
        existingInvestment.setTotalValue(investmentRequest.getTotalValue());
        existingInvestment.setQuantity(investmentRequest.getQuantity());
        existingInvestment.setUnitPrice(investmentRequest.getUnitPrice());
        existingInvestment.setUser(userService.getUserOrThrowIfNotExist(investmentRequest.getUserId()));

        return investmentMapper.toInvestmentResponse(investmentRepository.save(existingInvestment));
    }

    @Transactional
    public void deleteInvestment(Long investmentId, User user) {
        serviceValidator.throwIfIdIsNotValid(investmentId, ErrorMessages.INVALID_INVESTMENT_ID);
        investmentRepository.delete(getInvestmentOrThrowIfNotExist(investmentId, user));
    }

    @Transactional(readOnly = true)
    public List<InvestmentResponse> getAllInvestment(User user) {
        serviceValidator.throwIfIdIsNotValid(user.getUserId(), ErrorMessages.INVALID_USER_ID);

        return investmentRepository.findAllByUser(user)
                .stream()
                .map(investmentMapper::toInvestmentResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<InvestmentResponse> getInvestmentsBetweenDates(String from, String to, User user) {
        serviceValidator.throwIfIdIsNotValid(user.getUserId(), ErrorMessages.INVALID_USER_ID);

        if (from == null || to == null) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_PARAMS);
        }
        try {
            LocalDateTime fromDateTime = LocalDateTime.parse(from);
            LocalDateTime toDateTime = LocalDateTime.parse(to);

            return investmentRepository.findAllByUserIdAndCreatedAtBetween(user, fromDateTime, toDateTime)
                    .stream()
                    .map(investmentMapper::toInvestmentResponse)
                    .toList();

        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_FORMAT_PARAMS);
        }
    }

    private Investment getInvestmentOrThrowIfNotExist(Long investmentId, User user) {
        return investmentRepository.findByInvestmentIdAndUser(investmentId, user)
                .orElseThrow(() -> new InvestmentNotFoundException(messageService.getMessage(
                        ErrorMessages.INVESTMENT_NOT_FOUND, investmentId)));
    }
}
