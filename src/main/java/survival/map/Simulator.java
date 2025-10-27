package survival.map;

import survival.animals.Animal;
import survival.animals.Entity;
import survival.animals.Floras;
import survival.interfaces.Carnivore;
import survival.interfaces.SimLogger;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

// Симуляция
public class Simulator {

    private final Island island;
    private final Random random = new Random();

    private final long startTime;

    private SimLogger logger;

    public void setLogger(SimLogger logger) {
        this.logger = logger;
    }

    private void log(String msg) {
        if (logger != null) logger.log(msg);
        else System.out.println(msg);
    }

    public Simulator(Island island) {
        this.island = island;
        this.startTime = System.currentTimeMillis();
    }

    // Заселяет остров случайными животными и растениями
    public void populate(List<Class<? extends Animal>> animalTypes, List<Class<? extends Floras>> floraTypes) {

        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                Cell cell = island.getCell(x, y);

                // Случайное животное
                Class<? extends Animal> animalClass = animalTypes.get(random.nextInt(animalTypes.size()));
                try {
                    Animal sample = animalClass.getDeclaredConstructor().newInstance();
                    int count = 1 + random.nextInt(sample.maxPerCell);
                    for (int i = 0; i < count; i++) {
                        cell.addEntity(animalClass.getDeclaredConstructor().newInstance());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

                // Случайное растение
                if (random.nextDouble() < 0.5) { // 50% вероятность, что в клетке будут растения
                    Class<? extends Floras> floraClass = floraTypes.get(random.nextInt(floraTypes.size()));
                    try {
                        // создаём временный экземпляр растения, чтобы узнать его MAX количество животных этого вида на одной клетке
                        Floras flora = floraClass.getDeclaredConstructor().newInstance();

                        // случайное количество растений от 1 до maxPerCell
                        int count = 1 + random.nextInt(flora.getMaxPerCell());

                        // добавляем растения в клетку
                        for (int i = 0; i < count; i++) {
                            cell.addEntity(floraClass.getDeclaredConstructor().newInstance());
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    // Выполняет один шаг симуляции: движение, еду и размножение
    public void step() {

        moveAnimals();                          // 1. Двигаются животные
        eatAnimals();                           // 2. Едят животные
        printAnimalStats();                     // 2.1. Выводим количество животных
        reproduceAnimalsAndPlantsWithStats();   // 3. Размножаются животные и растения + статистика
    }

    private void moveAnimals() {
        List<MoveAction> moves = new ArrayList<>();
        // карта: целевая клетка → список животных, которые туда уже "собираются"
        Map<Cell, Map<Class<? extends Animal>, Integer>> plannedMoves = new HashMap<>();
        Set<Animal> movedAnimals = new HashSet<>(); // хранит животных, которые уже переместились

        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                Cell cell = island.getCell(x, y);
                List<Entity> entitiesCopy = new ArrayList<>(cell.getEntities());

                for (Entity e : entitiesCopy) {
                    if (e instanceof Animal a) {
                        // если уже перемещался — пропускаем
                        if (movedAnimals.contains(a)) continue;

                        // 20% шанс остаться на месте
                        if (random.nextInt(100) < 20) continue;

                        // Генерируем случайное направление в пределах шага животного
                        int dx = random.nextInt(2 * a.moveSteps + 1) - a.moveSteps;
                        int dy = random.nextInt(2 * a.moveSteps + 1) - a.moveSteps;

                        int newX = Math.min(Math.max(x + dx, 0), island.getWidth() - 1);
                        int newY = Math.min(Math.max(y + dy, 0), island.getHeight() - 1);

                        // Если не движется — пропускаем
                        if (newX == x && newY == y) continue;

                        Cell targetCell = island.getCell(newX, newY);

                        // --- Проверка лимита в целевой клетке ---
                        long currentCount = targetCell.getEntities().stream()
                                .filter(ent -> ent.getClass() == a.getClass())
                                .count();

                        // сколько животных уже "планируют" туда переместиться
                        int plannedCount = plannedMoves
                                .getOrDefault(targetCell, new HashMap<>())
                                .getOrDefault(a.getClass(), 0);

                        // если после перемещения не превысим лимит
                        if (currentCount + plannedCount < a.maxPerCell) {
                            moves.add(new MoveAction(a, cell, targetCell));

                            // увеличиваем "планируемое" количество
                            plannedMoves
                                    .computeIfAbsent(targetCell, c -> new HashMap<>())
                                    .merge(a.getClass(), 1, Integer::sum);

                            movedAnimals.add(a); // помечаем как перемещённое
                        }
                        // иначе животное остаётся на месте
                    }
                }
            }
        }

        // Выполняем накопленные перемещения
        for (MoveAction move : moves) {
            move.from.removeEntity(move.animal);
            move.to.addEntity(move.animal);
        }
    }

    // Едят животные
    private void eatAnimals() {
        Map<String, Map<String, Integer>> globalEatStats = new HashMap<>();

        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                Cell cell = island.getCell(x, y);
                List<Entity> entities = new ArrayList<>(cell.getEntities());

                for (Entity entity : entities) {
                    if (!(entity instanceof Animal predator)) continue;

                    Map<Class<? extends Entity>, Integer> diet = predator.getDiet();
                    if (diet == null || diet.isEmpty()) continue;

                    boolean ate = false;

                    for (Map.Entry<Class<? extends Entity>, Integer> entry : diet.entrySet()) {
                        if (ate) break;
                        Class<? extends Entity> preyType = entry.getKey();
                        int eatChance = entry.getValue();

                        List<Entity> potentialPreys = entities.stream()
                                .filter(e -> preyType.isAssignableFrom(e.getClass()))
                                .collect(Collectors.toList());

                        if (potentialPreys.isEmpty()) continue;

                        if (ThreadLocalRandom.current().nextInt(100) < eatChance) {
                            Entity victim = potentialPreys.get(ThreadLocalRandom.current().nextInt(potentialPreys.size()));
                            cell.removeEntity(victim);
                            ate = true;

                            String predatorKey = predator.getClass().getSimpleName();
                            String victimKey = victim.getClass().getSimpleName();

                            globalEatStats
                                    .computeIfAbsent(predatorKey, k -> new HashMap<>())
                                    .merge(victimKey, 1, Integer::sum);
                        }
                    }
                }
            }
        }

        // === Форматированный вывод сводки ===
        if (!globalEatStats.isEmpty()) {
            System.out.println("\n=== Сводка по видам ===");

            // Используем реальные символы из классов (через первый экземпляр)
            for (Map.Entry<String, Map<String, Integer>> entry : globalEatStats.entrySet()) {
                String predatorName = entry.getKey();
                String predatorSymbol = findSymbolByClassName(predatorName);
                Map<String, Integer> preyMap = entry.getValue();

                String preySummary = preyMap.entrySet().stream()
                        .map(e -> e.getValue() + " " + findSymbolByClassName(e.getKey()))
                        .collect(Collectors.joining(", "));

                System.out.printf("%s съел: %s%n", predatorSymbol, preySummary);
            }
        } else {
            System.out.println("Никто никого не съел в этом шаге.");
        }
    }

    /**
     * Находит символ по имени класса (например, "Boar" → 🐗)
     */
    private String findSymbolByClassName(String className) {
        // Проходим все клетки и ищем первый экземпляр с таким классом
        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                Cell cell = island.getCell(x, y);
                for (Entity e : cell.getEntities()) {
                    if (e.getClass().getSimpleName().equals(className)) {
                        return e.getSymbol();
                    }
                }
            }
        }
        // Если не нашли, возвращаем имя класса
        return className;
    }


    // Размножение животных и растений с общей статистикой
    private void reproduceAnimalsAndPlantsWithStats() {
        java.util.Map<String, Integer> animalBorn = new java.util.HashMap<>();
        java.util.Map<String, Integer> plantBorn = new java.util.HashMap<>();

        // Размножение животных
        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                Cell cell = island.getCell(x, y);
                List<Entity> animalsCopy = new ArrayList<>();
                for (Entity e : cell.getEntities())
                    if (e instanceof Animal) animalsCopy.add(e);

                for (Entity e : animalsCopy) {
                    Animal a = (Animal) e;
                    Animal baby = a.reproduceActual();
                    if (baby != null && cell.getEntities().stream()
                            .filter(ent -> ent.getClass() == a.getClass()).count() < a.maxPerCell) {
                        cell.addEntity(baby);
                        animalBorn.put(a.getSymbol(),
                                animalBorn.getOrDefault(a.getSymbol(), 0) + 1);
                    }
                }
            }
        }

        // Размножение растений
        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                Cell cell = island.getCell(x, y);
                List<Entity> plantsCopy = new ArrayList<>();
                for (Entity e : cell.getEntities())
                    if (e instanceof survival.animals.Floras) plantsCopy.add(e);

                for (Entity e : plantsCopy) {
                    Floras plant = (Floras) e;
                    Floras newPlant = plant.reproduceActual();

                    // проверяем лимит в клетке
                    long count = cell.getEntities().stream()
                            .filter(ent -> ent.getClass() == plant.getClass())
                            .count();

                    if (newPlant != null && count < plant.getMaxPerCell()) {
                        cell.addEntity(newPlant);
                        plantBorn.put(plant.getSymbol(),
                                plantBorn.getOrDefault(plant.getSymbol(), 0) + 1);
                    }
                }
            }
        }

        // Вывод сводки животные
        if (!animalBorn.isEmpty()) {
            StringBuilder sb = new StringBuilder("Размножение животных: ");
            boolean first = true;
            for (var entry : animalBorn.entrySet()) {
                if (!first) sb.append(", ");
                sb.append(entry.getKey()).append(" +").append(entry.getValue());
                first = false;
            }
            System.out.println(sb);
        } else {
            System.out.println("Размножение животных: никого не появилось");
        }

        // сводка по растениям
        if (!plantBorn.isEmpty()) {
            StringBuilder sb = new StringBuilder("Размножение растений: ");
            boolean first = true;
            for (var entry : plantBorn.entrySet()) {
                if (!first) sb.append(", ");
                sb.append(entry.getKey()).append(" +").append(entry.getValue());
                first = false;
            }
            System.out.println(sb);
        } else {
            System.out.println("Размножение растений: ничего не выросло");
        }
        System.out.println();
    }

    // Вспомогательный класс для хранения информации о перемещении
    private static class MoveAction {

        Animal animal;
        Cell from;
        Cell to;

        MoveAction(Animal animal, Cell from, Cell to) {
            this.animal = animal;
            this.from = from;
            this.to = to;
        }
    }

    // Выводит сводку по количеству животных и растений на всём острове
    public void printAnimalStats() {
        java.util.Map<String, Integer> animalCounts = new java.util.HashMap<>();
        java.util.Map<String, Integer> plantCounts = new java.util.HashMap<>();

        // Проходим все клетки острова и считаем животных и растения
        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                Cell cell = island.getCell(x, y);

                for (var entity : cell.getEntities()) {
                    if (entity instanceof survival.animals.Animal animal) {
                        animalCounts.put(animal.getSymbol(),
                                animalCounts.getOrDefault(animal.getSymbol(), 0) + 1);
                    } else if (entity instanceof survival.animals.Floras plant) {
                        plantCounts.put(plant.getSymbol(),
                                plantCounts.getOrDefault(plant.getSymbol(), 0) + 1);
                    }
                }
            }
        }

        // Вывод животных
        System.out.println("\nСводка по всему острову:");
        animalCounts.entrySet().stream()
                .sorted(java.util.Map.Entry.comparingByKey())
                .forEach(entry ->
                        System.out.println(entry.getKey() + " — " + entry.getValue())
                );

        // Вывод растений
        if (!plantCounts.isEmpty()) {
            System.out.println("\nКоличество растений:");
            plantCounts.entrySet().stream()
                    .sorted(java.util.Map.Entry.comparingByKey())
                    .forEach(entry ->
                            System.out.println(entry.getKey() + " — " + entry.getValue())
                    );
            System.out.println();
        }
    }

    // Проверка окончания симуляции
    // Проверка окончания симуляции
    public boolean isSimulationOver() {
        // 1. Проверка времени: прошло 1 минута (60_000 мс)
        long elapsed = System.currentTimeMillis() - startTime;
        if (elapsed >= 60_000) { // можно поменять на 10_000 для теста
            System.out.println("\n⏰ Симуляция завершена: прошло 1 минута реального времени.");
            return true;
        }

        // 2. Проверка: остались только Carnivore
        boolean onlyCarnivores = true;

        outerLoop:
        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                for (Entity e : island.getCell(x, y).getEntities()) {
                    if (e instanceof Animal a && !(a instanceof Carnivore)) {
                        // Найдено травоядное или всеядное
                        onlyCarnivores = false;
                        break outerLoop;
                    } else if (e instanceof Floras) {
                        // Растения на острове — тоже не только хищники
                        onlyCarnivores = false;
                        break outerLoop;
                    }
                }
            }
        }

        if (onlyCarnivores) {
            System.out.println("\n🦁 Симуляция завершена: на острове остались только хищники.");
            return true;
        }

        // Иначе продолжаем
        return false;
    }

    /*public boolean isSimulationOver() {
        // 1. Проверка времени: прошло 1 минута (60_000 мс)
        long elapsed = System.currentTimeMillis() - startTime;
        if (elapsed >= 10_000) {
            System.out.println("\n⏰ Симуляция завершена: прошло 1 минута реального времени.");
            return true;
        }*/

//        // 2. Проверка: остались только хищники
//        boolean hasNonPredatorsOrPlants = false;
//
//        outer:
//        for (int y = 0; y < island.getHeight(); y++) {
//            for (int x = 0; x < island.getWidth(); x++) {
//                for (Entity e : island.getCell(x, y).getEntities()) {
//                    // Любое растение или травоядное/все, кто не Carnivore
//                    if (e instanceof Flora || e instanceof Herbivore || e instanceof Omnivore) {
//                        hasNonPredatorsOrPlants = true;
//                        break outer; // сразу выходим, нашлось хоть одно
//                    }
//                }
//            }
//        }
//
//        if (!hasNonPredatorsOrPlants) {
//            System.out.println("\n🦁 Симуляция завершена: на острове остались только хищники.");
//            return true;
//        }
//
//        // Иначе симуляция продолжается



}