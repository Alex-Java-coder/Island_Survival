package survival.animals.carnivores;

import survival.animals.Animal;
import survival.animals.herbivores.Rabbit;
import survival.animals.omnivores.Duck;
import survival.animals.omnivores.Mouse;
import survival.interfaces.Carnivore;

// Удав Boa "🐍"

public class Boa extends Animal implements Carnivore {
    public Boa() {
        super("Boa", "🐍", 1, 30, 30);

        diet.put(Fox.class, 15);
        diet.put(Rabbit.class, 20);
        diet.put(Mouse.class, 40);
        diet.put(Duck.class, 10);
    }
}
