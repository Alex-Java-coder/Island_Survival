package survival.animals.herbivores;

import survival.animals.Animal;
import survival.animals.floras.Plant;
import survival.interfaces.Herbivore;

// Гусеница Caterpillar "🐛"

public class Caterpillar extends Animal implements Herbivore {

    public Caterpillar() {
        super("Caterpillar", "🐛", 0, 100, 10);

        diet.put(Plant.class, 100);
    }
}
