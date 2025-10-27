package survival.animals.omnivores;

import survival.animals.Animal;
import survival.animals.floras.Plant;
import survival.animals.herbivores.Caterpillar;
import survival.interfaces.Omnivore;

// Утка Duck "🦆"

public class Duck extends Animal implements Omnivore {

    public Duck() {
        super("Duck", "🦆", 4, 50, 30);

        diet.put(Caterpillar.class, 90);
        diet.put(Plant.class, 100);
    }
}
