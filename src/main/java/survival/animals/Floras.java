package survival.animals;

import java.util.Random;

// Базовый класс для всех видов растительности
public abstract class Floras extends Entity {
    // MAX количество растений этого вида на одной клетке
    protected int maxPerCell;
    // Вероятность размножения в процентах (всем ставлю 30%)
    protected int reproduceChance;
    // Можно ли съесть это растение (например, трава — да, дерево — нет)
    protected boolean isEdible;

    protected Random random = new Random();

    public Floras(String name, String symbol, int maxPerCell, int reproduceChance, boolean isEdible) {
        super(name, symbol);
        this.maxPerCell = maxPerCell;
        this.reproduceChance = reproduceChance;
        this.isEdible = isEdible;
    }

    // Шанс размножения
    public Floras reproduceActual() {

        if (random.nextInt(100) < reproduceChance) {
            try {
                return this.getClass().getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    // Проверка, съедобное ли растение
    public boolean isEdible() {
        return isEdible;
    }

    @Override
    public void step() {
        // Растения не двигаются
    }

    // Возвращает максимальное количество растений в одной клетке
    public int getMaxPerCell() {
        return maxPerCell;
    }
}