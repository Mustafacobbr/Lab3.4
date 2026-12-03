package enums;

public enum FurnitureType {
    TABLE("Стол", 4),
    CHAIR("Стул", 2);

    private final String title;
    private final int requiredWood;

    FurnitureType(String title, int requiredWood) {
        this.title = title;
        this.requiredWood = requiredWood;
    }

    public String getTitle() { return title; }
    public int getRequiredWood() { return requiredWood; }
}
