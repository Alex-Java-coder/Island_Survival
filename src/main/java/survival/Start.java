package survival;

import survival.animals.Animal;
import survival.animals.Floras;
import survival.animals.carnivores.*;
import survival.animals.floras.Plant;
import survival.animals.floras.TropicalTree;
import survival.animals.herbivores.*;
import survival.animals.omnivores.Boar;
import survival.animals.omnivores.Duck;
import survival.animals.omnivores.Mouse;
import survival.map.Island;
import survival.map.Simulator;

import java.util.Arrays;
import java.util.List;

// Старт - если не понятно
public class Start {

    public static void main(String[] args) {
        Island island = new Island(100, 20);
        Simulator simulator = new Simulator(island);

        List<Class<? extends Animal>> animals = Arrays.asList( // сюда добавлять новых животных для заселения
                Wolf.class, Rabbit.class, Caterpillar.class, Boar.class,
                Bear.class, Boa.class, Eagle.class, Fox.class, Buffalo.class,
                Deer.class, Goat.class, Horse.class, Sheep.class, Duck.class,
                Mouse.class
        );
        List<Class<? extends Floras>> floras = Arrays.asList( // сюда добавлять новые виды растений для заселения
                Plant.class, TropicalTree.class
        );

        simulator.populate(animals, floras);

        System.out.println("Начальная заселённость завершена.");
        island.display();
        simulator.printAnimalStats();

        int step = 1;
        while (!simulator.isSimulationOver()) {
            System.out.println("\nШаг " + step + ":");
            simulator.step();
            island.display();
            step++;
        }

    }
}