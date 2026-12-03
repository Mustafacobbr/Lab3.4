package models;

import enums.FurnitureType;
import interfaces.Usable;
import records.Dimensions;
import java.util.Objects;

public class Furniture extends WorldObject implements Usable {
    private final FurnitureType type;
    private final Dimensions dimensions;
    private int durability;

    public Furniture(FurnitureType type, Dimensions dimensions) {
        super(type.getTitle());
        this.type = type;
        this.dimensions = dimensions;
        this.durability = 100;
    }

    public FurnitureType getType() { return type; }
    public Dimensions getDimensions() { return dimensions; }

    @Override
    public String use() {
        if (durability > 0) durability -= 5;
        return "Использован предмет обстановки: " + name + " (" + dimensions + "), прочность: " + durability + "%";
    }

    @Override
    public String describeState() {
        return name + " размером " + dimensions + " готов к использованию.";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Furniture furniture = (Furniture) o;
        return durability == furniture.durability &&
               type == furniture.type &&
               Objects.equals(dimensions, furniture.dimensions);
    }

    @Override
    public int hashCode() { return Objects.hash(super.hashCode(), type, dimensions, durability); }

    @Override
    public String toString() {
        return "Furniture{type=" + type + ", dimensions=" + dimensions + ", durability=" + durability + "}";
    }
}
