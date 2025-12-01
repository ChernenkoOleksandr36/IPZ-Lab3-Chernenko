package work3.task1;

public class BaseImage implements Image {
    private String filename;
    private int width;
    private int height;
    private int[][] pixelData;
    private boolean loaded = false;

    public BaseImage(String filename, int width, int height) {
        this.filename = filename;
        this.width = width;
        this.height = height;
        System.out.println("Створено об'єкт BaseImage для: " + filename);
    }

    @Override
    public void load() {
        if (!loaded) {
            System.out.println("Завантаження великого зображення з диска: " + filename);
            // Імітація завантаження великого зображення
            pixelData = new int[width][height];
            for (int i = 0; i < width; i++) {
                for (int j = 0; j < height; j++) {
                    // Генерація тестових даних
                    pixelData[i][j] = (i * j) & 0xFFFFFF; // RGB колір
                }
            }
            loaded = true;
            System.out.println("Зображення " + filename + " завантажено в пам'ять");
        }
    }

    @Override
    public void unload() {
        if (loaded) {
            System.out.println("Вивантаження зображення з пам'яті: " + filename);
            pixelData = null;
            loaded = false;
        }
    }

    @Override
    public int getPixelColor(int x, int y) {
        if (!loaded) {
            throw new IllegalStateException("Зображення не завантажено");
        }
        if (x < 0 || x >= width || y < 0 || y >= height) {
            throw new IllegalArgumentException("Координати поза межами зображення");
        }
        System.out.println("Метод getPixelColor з параметрами x=" + x + " y=" + y);
        return pixelData[x][y];
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }
}