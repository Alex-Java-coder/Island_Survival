package survival.animals.herbivores;

import survival.animals.Animal;
import survival.animals.floras.Plant;
import survival.interfaces.Herbivore;

// Коза Goat "🐐"

public class Goat extends Animal implements Herbivore {

    public Goat() {
        super("Goat", "🐐", 3, 30, 10);

        diet.put(Plant.class, 100);
    }
}
