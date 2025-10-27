package survival.animals.omnivores;

import survival.animals.Animal;
import survival.animals.floras.Plant;
import survival.animals.herbivores.Caterpillar;
import survival.interfaces.Omnivore;

// Кабан Boar "🐗"

public class Boar extends Animal implements Omnivore {

    public Boar() {
        super("Boar", "🐗", 2, 50, 30);

        diet.put(Mouse.class, 50);
        diet.put(Caterpillar.class, 90);
        diet.put(Plant.class, 100);
    }
}