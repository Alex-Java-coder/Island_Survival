package survival.map;

// Представляет остров с сеткой клеток
// На каждой клетке находятся животные и растения

public class Island {

    private final int width;
    private final int height;
    private final Cell[][] cells;

    public Island(int width, int height) {

        this.width = width;
        this.height = height;
        cells = new Cell[height][width];
        for (int y = 0; y < height; y++)
            for (int x = 0; x < width; x++)
                cells[y][x] = new Cell();
    }

    public Cell getCell(int x, int y) {
        return cells[y][x];
    }

    public int getWidth() { return width; }

    public int getHeight() { return height; }

    // Вывод клетки
    public void display() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                System.out.print(cells[y][x].displayContents() + "\t");
            }
            System.out.println();
        }
    }
}