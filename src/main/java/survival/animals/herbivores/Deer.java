package survival.animals.herbivores;

import survival.animals.Animal;
import survival.animals.floras.Plant;
import survival.interfaces.Herbivore;

// Олень Deer "🦌"

public class Deer extends Animal implements Herbivore {

    public Deer() {
        super("Deer", "🦌", 4, 20, 10);

        diet.put(Plant.class, 100);
    }
}
