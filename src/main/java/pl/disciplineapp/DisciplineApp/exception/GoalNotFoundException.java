package pl.disciplineapp.DisciplineApp.exception;

public class GoalNotFoundException extends RuntimeException{
    public GoalNotFoundException(String message) {
        super(message);
    }
}
