package survival.animals.carnivores;

import survival.animals.Animal;
import survival.animals.herbivores.*;
import survival.animals.omnivores.Boar;
import survival.animals.omnivores.Duck;
import survival.animals.omnivores.Mouse;
import survival.interfaces.Carnivore;

// Медведь Bear "🐻"

public class Bear extends Animal implements Carnivore {
    public Bear() {
        super("Bear", "🐻", 2, 10, 30);

        diet.put(Boa.class, 80);
        diet.put(Horse.class, 40);
        diet.put(Deer.class, 80);
        diet.put(Rabbit.class, 80);
        diet.put(Mouse.class, 90);
        diet.put(Goat.class, 70);
        diet.put(Sheep.class, 70);
        diet.put(Boar.class, 50);
        diet.put(Buffalo.class, 20);
        diet.put(Duck.class, 10);
    }
}
