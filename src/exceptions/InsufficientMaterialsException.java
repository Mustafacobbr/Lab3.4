package exceptions;

public class InsufficientMaterialsException extends Exception {
    private final int available;
    private final int required;

    public InsufficientMaterialsException(String itemName, int available, int required) {
        super("Недостаточно материалов для создания: " + itemName);
        this.available = available;
        this.required = required;
    }

    @Override
    public String getMessage() {
        return String.format("%s (Доступно древесины: %d, требуется: %d)", 
                super.getMessage(), available, required);
    }
}
