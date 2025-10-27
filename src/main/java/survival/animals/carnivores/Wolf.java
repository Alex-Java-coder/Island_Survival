package survival.animals.carnivores;

import survival.animals.Animal;
import survival.animals.herbivores.*;
import survival.animals.omnivores.Boar;
import survival.animals.omnivores.Duck;
import survival.animals.omnivores.Mouse;
import survival.interfaces.Carnivore;

// Волк Wolf "🐺"

public class    Wolf extends Animal implements Carnivore {
    public Wolf() {
        super("Wolf", "🐺", 3, 30, 30);

        diet.put(Horse.class, 10);
        diet.put(Deer.class, 15);
        diet.put(Rabbit.class, 60);
        diet.put(Mouse.class, 80);
        diet.put(Goat.class, 60);
        diet.put(Sheep.class, 70);
        diet.put(Boar.class, 15);
        diet.put(Buffalo.class, 10);
        diet.put(Duck.class, 40);
    }
}
