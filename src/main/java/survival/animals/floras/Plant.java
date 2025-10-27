package survival.animals.floras;

import survival.animals.Floras;
import survival.interfaces.Flora;

// Растение Plant "🌿"

public class Plant extends Floras implements Flora {

    public Plant() {
        super("Plant", "🌿", 100, 10, true);
    }

    @Override
    public void step() {
        // Растения не двигаются и не едят
    }

    @Override
    public String toString() {
        return symbol;
    }
}
