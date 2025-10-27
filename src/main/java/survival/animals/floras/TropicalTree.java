package survival.animals.floras;

import survival.animals.Floras;
import survival.interfaces.Flora;

// Тропическое дерево TropicalTree "🌴"

public class TropicalTree extends Floras implements Flora {

    public TropicalTree() {
        super("TropicalTree", "🌴", 11, 10, false);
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
