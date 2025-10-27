package survival.animals;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

// Абстрактный класс для всех животных.
// Определяет параметры движения, еды и размножения.

public abstract class Animal extends Entity {

    // Перемещение по карте MAX клеток
    public int moveSteps;
    // MAX количество животных этого вида на одной клетке
    public int maxPerCell;

    // Вероятность размножения в процентах (всем ставлю 30%)
    public int reproduceChance;

    protected Random random = new Random();

    // Для диеты
    protected java.util.Map<Class<? extends Entity>, Integer> diet = new java.util.HashMap<>();

    public Animal(String name, String symbol, int moveSteps, int maxPerCell, int reproduceChance) {
        super(name, symbol);
        this.moveSteps = moveSteps;
        this.maxPerCell = maxPerCell;
        this.reproduceChance = reproduceChance;
    }

    // Еда
    public List<Entity> eat(List<Entity> nearbyEntities) {
        List<Entity> toRemove = new ArrayList<>();
        java.util.Map<String, Integer> eatSummary = new java.util.HashMap<>();

        for (Entity e : nearbyEntities) {
            Integer chance = diet.get(e.getClass());
            if (chance != null && random.nextInt(100) < chance) {
                toRemove.add(e);
                eatSummary.put(e.getSymbol(), eatSummary.getOrDefault(e.getSymbol(), 0) + 1);
            }
        }

        nearbyEntities.removeAll(toRemove);

        // Возвращаем список съеденных (для учёта в Simulator)
        return toRemove;
    }

    // Размножение с вероятностью reproduceChance.
    public Animal reproduceActual() {

        if (random.nextInt(100) < reproduceChance) {
            try {
                return this.getClass().getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    @Override
    public void step() {
    }

    public Map<Class<? extends Entity>, Integer> getDiet() {
        return diet;
    }
}
