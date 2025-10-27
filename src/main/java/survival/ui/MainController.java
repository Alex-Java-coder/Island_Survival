package survival.ui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import survival.animals.Animal;
import survival.animals.Floras;
import survival.animals.carnivores.*;
import survival.animals.herbivores.*;
import survival.animals.omnivores.*;
import survival.animals.floras.*;
import survival.map.Island;
import survival.map.Simulator;
import survival.interfaces.SimLogger;

import java.util.*;

public class MainController implements SimLogger {

    @FXML private TextField widthField;
    @FXML private TextField heightField;
    @FXML private TextArea mainOutput;
    @FXML private TextArea summaryOutput;
    @FXML private TextArea outputArea;
    @FXML private Button startButton;
    @FXML private Button stopButton;

    private Simulator simulator;
    private Island island;
    private Timer timer;

    @FXML
    private void initialize() {
        startButton.setOnAction(e -> startSimulation());
        stopButton.setOnAction(e -> stopSimulation());
    }

    private void startSimulation() {
        int width = Integer.parseInt(widthField.getText());
        int height = Integer.parseInt(heightField.getText());

        island = new Island(width, height);
        simulator = new Simulator(island);
        simulator.setLogger(this); // подключаем вывод в TextArea

        List<Class<? extends Animal>> animals = Arrays.asList(
                Wolf.class, Fox.class, Bear.class, Boa.class, Eagle.class,
                Rabbit.class, Deer.class, Goat.class, Sheep.class, Horse.class, Buffalo.class,
                Boar.class, Duck.class, Mouse.class, Caterpillar.class
        );
        List<Class<? extends Floras>> floras = Arrays.asList(Plant.class, TropicalTree.class);


        simulator.populate(animals, floras);

//        mainOutput.clear();
//        summaryOutput.clear();
//        outputArea.clear();

        log("🏝️ Остров создан " + width + "x" + height + "\nНачало симуляции...\n");

        if (timer != null) timer.cancel();
        timer = new Timer(true);

        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                Platform.runLater(() -> stepSimulation());
            }
        }, 1000, 2000);
    }

    private void stepSimulation() {
        if (simulator.isSimulationOver()) {
            stopSimulation();
            log("⏹️ Симуляция завершена.\n");
            return;
        }

        simulator.step();
        mainOutput.appendText(simulatorSummary());
    }

    private String simulatorSummary() {
        // для компактного отображения (пример)
        StringBuilder sb = new StringBuilder();
        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                sb.append(island.getCell(x, y).displayContents()).append("\t");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    private void stopSimulation() {
        if (timer != null) timer.cancel();
        log("\n⏹️ Симуляция остановлена пользователем.\n");
    }

    @Override
    public void log(String message) {
        Platform.runLater(() -> summaryOutput.appendText(message + "\n"));
    }
}
