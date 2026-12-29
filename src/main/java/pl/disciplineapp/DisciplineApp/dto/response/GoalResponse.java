package pl.disciplineapp.DisciplineApp.dto.response;

import java.time.LocalDateTime;

public record GoalResponse(
        Long goalId,
        String title,
        String goalDescription,
        LocalDateTime deadline,
        LocalDateTime createdAt) {
}
