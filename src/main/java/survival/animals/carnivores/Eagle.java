package survival.animals.carnivores;

import survival.animals.Animal;
import survival.animals.herbivores.Rabbit;
import survival.animals.omnivores.Duck;
import survival.animals.omnivores.Mouse;
import survival.interfaces.Carnivore;

// Орел Eagle "🦅"

public class Eagle extends Animal implements Carnivore {
    public Eagle() {
        super("Eagle", "🦅", 3, 20, 30);

        diet.put(Fox.class, 10);
        diet.put(Rabbit.class, 90);
        diet.put(Mouse.class, 90);
        diet.put(Duck.class, 80);
    }
}
