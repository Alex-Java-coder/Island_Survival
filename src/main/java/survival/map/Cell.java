package survival.map;

import survival.animals.Entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Одна клетка острова
// Хранит список всех сущностей
public class Cell {

    private final List<Entity> entities = new ArrayList<>();

    public List<Entity> getEntities() {
        return entities;
    }

    public void addEntity(Entity e) {
        entities.add(e);
    }

    public void removeEntity(Entity e) {
        entities.remove(e);
    }

    // Возвращает содержимое клетки
    public String displayContents() {

        if (entities.isEmpty()) return "[]";

        Map<String, Integer> counts = new HashMap<>();
        for (Entity e : entities) {
            counts.put(e.getSymbol(), counts.getOrDefault(e.getSymbol(), 0) + 1);
        }

        StringBuilder sb = new StringBuilder("[");
        boolean first = true;
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            if (!first) sb.append(", ");
            sb.append(entry.getKey()).append(":").append(entry.getValue());
            first = false;
        }
        sb.append("]");
        return sb.toString();
    }
}
