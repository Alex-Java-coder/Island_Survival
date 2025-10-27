package survival.animals.herbivores;

import survival.animals.Animal;
import survival.animals.floras.Plant;
import survival.interfaces.Herbivore;

// Овца Sheep "🐑"

public class Sheep extends Animal implements Herbivore {

    public Sheep() {
        super("Sheep", "🐑", 3, 50, 10);

        diet.put(Plant.class, 100);
    }
}
