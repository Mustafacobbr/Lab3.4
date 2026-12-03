package enums;

public enum Mood {
    UNCOMFORTABLE("испытывает неудобство"),
    FOCUSED("сосредоточен на работе"),
    SATISFIED("наслаждается полным удобством");

    private final String state;

    Mood(String state) { this.state = state; }
    public String getState() { return state; }
}
