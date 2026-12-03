package models;

import java.util.Objects;

public abstract class WorldObject {
    protected final String name;

    protected WorldObject(String name) { this.name = name; }
    public String getName() { return name; }
    public abstract String describeState();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WorldObject that = (WorldObject) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() { return Objects.hash(name); }

    @Override
    public String toString() { return name; }
}
