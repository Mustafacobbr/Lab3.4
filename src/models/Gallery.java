package models;

import interfaces.Craftable;
import java.util.Objects;

public class Gallery extends WorldObject implements Craftable {
    private boolean finished;
    private int storageCapacityBonus;
    private boolean secretExitOpen;

    public Gallery(String name, int storageCapacityBonus) {
        super(name);
        this.storageCapacityBonus = storageCapacityBonus;
        this.finished = false;
        this.secretExitOpen = false;
    }

    @Override
    public boolean isFinished() { return finished; }

    @Override
    public void completeWork() {
        this.finished = true;
        this.secretExitOpen = true;
        System.out.println("Работа над объектом [" + name + "] завершена! Открыт черный ход и кладовая увеличена на " + storageCapacityBonus + " ед.");
    }

    public int getStorageCapacityBonus() { return finished ? storageCapacityBonus : 0; }
    public boolean canPassFreely() { return secretExitOpen; }

    @Override
    public String describeState() {
        return finished ? "Галерея готова и служит черным ходом и кладовой." : "Галерея еще строится.";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Gallery gallery = (Gallery) o;
        return finished == gallery.finished &&
               storageCapacityBonus == gallery.storageCapacityBonus &&
               secretExitOpen == gallery.secretExitOpen;
    }

    @Override
    public int hashCode() { return Objects.hash(super.hashCode(), finished, storageCapacityBonus, secretExitOpen); }

    @Override
    public String toString() {
        return "Gallery{name='" + name + "', finished=" + finished + ", bonus=" + storageCapacityBonus + "}";
    }
}
