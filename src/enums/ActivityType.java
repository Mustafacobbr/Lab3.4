package enums;

public enum ActivityType {
    EATING("прием пищи"),
    WRITING("письмо в дневнике"),
    WALKING("прогулка через галерею");

    private final String description;

    ActivityType(String description) { this.description = description; }
    public String getDescription() { return description; }
}
