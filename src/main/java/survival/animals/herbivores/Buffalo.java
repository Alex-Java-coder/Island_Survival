package survival.animals.herbivores;

import survival.animals.Animal;
import survival.animals.floras.Plant;
import survival.interfaces.Herbivore;

// Буйвол Buffalo "🐃"

public class Buffalo extends Animal implements Herbivore {

    public Buffalo() {
        super("Buffalo", "🐃", 3, 10, 10);

        diet.put(Plant.class, 100);
    }
}
