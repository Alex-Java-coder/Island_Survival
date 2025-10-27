package survival.animals.herbivores;

import survival.animals.Animal;
import survival.animals.floras.Plant;
import survival.interfaces.Herbivore;

// Лошадь Horse "🐎"

public class Horse extends Animal implements Herbivore {

    public Horse() {
        super("Horse", "🐎", 4, 20, 10);

        diet.put(Plant.class, 100);
    }
}
