package exceptions;

public class InvalidScenarioStateException extends RuntimeException {
    private final String action;

    public InvalidScenarioStateException(String action) {
        super("Невозможно выполнить действие без необходимой обстановки");
        this.action = action;
    }

    @Override
    public String getMessage() {
        return String.format("%s: [%s]", super.getMessage(), action);
    }
}
