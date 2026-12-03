package records;

public record Dimensions(double length, double width, double height) {
    @Override
    public String toString() {
        return String.format("%.1fx%.1fx%.1f м", length, width, height);
    }
}
