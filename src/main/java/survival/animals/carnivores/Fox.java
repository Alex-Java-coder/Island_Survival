package survival.animals.carnivores;

import survival.animals.Animal;
import survival.animals.herbivores.Caterpillar;
import survival.animals.herbivores.Rabbit;
import survival.animals.omnivores.Duck;
import survival.animals.omnivores.Mouse;
import survival.interfaces.Carnivore;

// Лиса Fox "🦊"

public class Fox extends Animal implements Carnivore {
    public Fox() {
        super("Fox", "🦊", 2, 30, 30);

        diet.put(Rabbit.class, 70);
        diet.put(Mouse.class, 90);
        diet.put(Duck.class, 60);
        diet.put(Caterpillar.class, 40);
    }
}
