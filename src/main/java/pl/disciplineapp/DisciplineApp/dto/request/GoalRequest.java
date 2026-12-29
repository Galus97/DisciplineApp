package pl.disciplineapp.DisciplineApp.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class GoalRequest {
    @NotBlank
    private String title;

    private String goalDescription;

    private LocalDateTime deadline;
}
