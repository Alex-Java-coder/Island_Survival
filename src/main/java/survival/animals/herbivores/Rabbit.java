package survival.animals.herbivores;

import survival.animals.Animal;
import survival.animals.floras.Plant;
import survival.interfaces.Herbivore;

// Кролик Rabbit "🐇"

public class Rabbit extends Animal implements Herbivore {

    public Rabbit() {
        super("Rabbit", "🐇", 2, 100, 10);

        diet.put(Plant.class, 100);
    }
}
