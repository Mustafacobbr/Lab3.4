import enums.ActivityType;
import enums.FurnitureType;
import exceptions.InsufficientMaterialsException;
import exceptions.InvalidScenarioStateException;
import models.Gallery;
import models.Survivor;
import records.Dimensions;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();

        int initialWood = random.nextInt(4) + 2;
        int galleryBonus = random.nextInt(6) + 5;
        boolean tryActivityEarly = random.nextBoolean();

        System.out.println("=== Начало симуляции (Вариант 96282877) ===");
        Survivor hero = new Survivor("Робинзон", initialWood, 5);
        Gallery gallery = new Gallery("Подземная галерея", galleryBonus);

        System.out.println("Начальное состояние: " + hero.describeState() + ", запас дерева: " + initialWood);

        hero.finishGallery(gallery);
        hero.useSecretPassage(gallery);
        hero.useSecretPassage(gallery);

        if (tryActivityEarly) {
            System.out.println("\n--- Попытка насладиться ужином до изготовления мебели ---");
            try {
                hero.performActivity(ActivityType.EATING);
            } catch (InvalidScenarioStateException e) {
                System.out.println("Исключение перехвачено: " + e.getMessage());
            }
        }

        System.out.println("\n--- Изготовление самых необходимых предметов обстановки ---");
        craftWithRetry(hero, FurnitureType.TABLE, new Dimensions(1.5, 0.8, 0.75), random);
        craftWithRetry(hero, FurnitureType.CHAIR, new Dimensions(0.5, 0.5, 0.9), random);

        System.out.println("\n--- Использование новой мебели ---");
        try {
            hero.performActivity(ActivityType.EATING);
            hero.performActivity(ActivityType.WRITING);
        } catch (InvalidScenarioStateException e) {
            System.out.println("Ошибка состояния: " + e.getMessage());
        }

        System.out.println("\n=== Итоговое состояние: " + hero.describeState() + " ===");
    }

    private static void craftWithRetry(Survivor hero, FurnitureType type, Dimensions dim, Random random) {
        try {
            hero.craftFurniture(type, dim);
        } catch (InsufficientMaterialsException e) {
            System.out.println("Внимание: " + e.getMessage());
            System.out.println("Герой отправляется за дополнительной древесиной в расширенную кладовую...");
            hero.gatherWood(random.nextInt(4) + 4);
            try {
                hero.craftFurniture(type, dim);
            } catch (InsufficientMaterialsException ex) {
                System.out.println("Критическая нехватка ресурсов: " + ex.getMessage());
            }
        }
    }
}
