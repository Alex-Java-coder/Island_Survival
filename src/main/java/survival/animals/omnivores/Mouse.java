package survival.animals.omnivores;

import survival.animals.Animal;
import survival.animals.floras.Plant;
import survival.animals.herbivores.Caterpillar;
import survival.interfaces.Omnivore;

// Мышь Mouse "🐁"

public class Mouse extends Animal implements Omnivore {

    public Mouse() {
        super("Mouse", "🐁", 1, 100, 30);

        diet.put(Caterpillar.class, 80);
        diet.put(Plant.class, 100);
    }
}