package work3.task1;

public class ImageProxy implements Image {
    private BaseImage realImage;
    private String filename;
    private int width;
    private int height;

    public ImageProxy(String filename, int width, int height) {
        this.filename = filename;
        this.width = width;
        this.height = height;
        System.out.println("Створено проксі для: " + filename);
    }

    @Override
    public void load() {
        if (realImage == null) {
            realImage = new BaseImage(filename, width, height);
        }
        realImage.load();
    }

    @Override
    public void unload() {
        if (realImage != null) {
            realImage.unload();
        }
    }

    @Override
    public int getPixelColor(int x, int y) {
        load(); // Ліниве завантаження при першому зверненні
        return realImage.getPixelColor(x, y);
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
