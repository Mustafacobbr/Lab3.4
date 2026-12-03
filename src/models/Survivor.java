package models;

import enums.ActivityType;
import enums.FurnitureType;
import enums.Mood;
import exceptions.InsufficientMaterialsException;
import exceptions.InvalidScenarioStateException;
import records.Dimensions;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Survivor extends WorldObject {
    private int woodStock;
    private int maxStorageCapacity;
    private Mood mood;
    private boolean outsideTent;
    private final List<Furniture> furnitureList;

    public Survivor(String name, int initialWood, int baseCapacity) {
        super(name);
        this.woodStock = initialWood;
        this.maxStorageCapacity = baseCapacity;
        this.mood = Mood.FOCUSED;
        this.outsideTent = false;
        this.furnitureList = new ArrayList<>();
    }

    public void finishGallery(Gallery gallery) {
        gallery.completeWork();
        this.maxStorageCapacity += gallery.getStorageCapacityBonus();
        System.out.println(name + " увеличил вместимость кладовой до " + maxStorageCapacity + " ед.");
    }

    public void useSecretPassage(Gallery gallery) {
        if (gallery.canPassFreely()) {
            this.outsideTent = !this.outsideTent;
            String location = outsideTent ? "вышел наружу через черный ход" : "вернулся в палатку через галерею";
            System.out.println(name + " свободно " + location + ".");
        } else {
            System.out.println(name + " не может пройти: галерея еще не готова.");
        }
    }

    public void gatherWood(int amount) {
        int spaceLeft = maxStorageCapacity - woodStock;
        int added = Math.min(amount, spaceLeft);
        woodStock += added;
        System.out.println(name + " пополнил кладовую древесиной (+ " + added + " ед.). Текущий запас: " + woodStock + "/" + maxStorageCapacity);
    }

    public void craftFurniture(FurnitureType type, Dimensions dimensions) throws InsufficientMaterialsException {
        if (woodStock < type.getRequiredWood()) {
            throw new InsufficientMaterialsException(type.getTitle(), woodStock, type.getRequiredWood());
        }
        woodStock -= type.getRequiredWood();
        Furniture item = new Furniture(type, dimensions);
        furnitureList.add(item);
        System.out.println(name + " изготовил необходимый предмет обстановки: " + item.describeState() + " (Остаток дерева: " + woodStock + ")");
    }

    public void performActivity(ActivityType activity) {
        boolean hasTable = hasFurniture(FurnitureType.TABLE);
        boolean hasChair = hasFurniture(FurnitureType.CHAIR);

        if (!hasTable || !hasChair) {
            this.mood = Mood.UNCOMFORTABLE;
            throw new InvalidScenarioStateException("Попытка выполнить [" + activity.getDescription() + "] без стола и стула. Герой " + mood.getState() + ".");
        }

        for (Furniture f : furnitureList) {
            System.out.println("  -> " + f.use());
        }
        this.mood = Mood.SATISFIED;
        System.out.println(name + " выполняет [" + activity.getDescription() + "] с полным удобством и " + mood.getState() + "!");
    }

    private boolean hasFurniture(FurnitureType type) {
        for (Furniture f : furnitureList) {
            if (f.getType() == type) return true;
        }
        return false;
    }

    @Override
    public String describeState() {
        return name + " (Настроение: " + mood.getState() + ", предметов мебели: " + furnitureList.size() + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Survivor survivor = (Survivor) o;
        return woodStock == survivor.woodStock &&
               maxStorageCapacity == survivor.maxStorageCapacity &&
               outsideTent == survivor.outsideTent &&
               mood == survivor.mood &&
               Objects.equals(furnitureList, survivor.furnitureList);
    }

    @Override
    public int hashCode() { return Objects.hash(super.hashCode(), woodStock, maxStorageCapacity, mood, outsideTent, furnitureList); }

    @Override
    public String toString() {
        return "Survivor{name='" + name + "', mood=" + mood + ", furniture=" + furnitureList + "}";
    }
}
