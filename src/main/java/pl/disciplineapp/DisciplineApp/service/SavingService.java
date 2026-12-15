package pl.disciplineapp.DisciplineApp.service;

import org.springframework.data.domain.Pageable;
import pl.disciplineapp.DisciplineApp.dto.request.SavingRequest;
import pl.disciplineapp.DisciplineApp.dto.response.SavingResponse;
import pl.disciplineapp.DisciplineApp.model.Saving;
import pl.disciplineapp.DisciplineApp.model.User;

import java.util.List;

public interface SavingService {
    SavingResponse getSavingResponse(Long savingId, User user);

    SavingResponse saveSaving(SavingRequest savingRequest, User user);

    void deleteSaving(Long savingId, User user);

    SavingResponse updateSaving(SavingRequest savingRequest, User user);

    List<SavingResponse> getAllSaving(User user, Pageable pageable);

    List<SavingResponse> getSavingBetweenDates(User user, String from, String to, Pageable pageable);
}
