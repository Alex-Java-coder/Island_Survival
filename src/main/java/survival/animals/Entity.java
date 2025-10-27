package survival.animals;

// Базовый класс для всех сущностей — животных и растений
// Содержит общие поля: имя и символ

public abstract class Entity {
    protected String name;
    protected String symbol;

    public Entity(String name, String symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public abstract void step();
}
