package work3.task1;

public interface Image {
    int getPixelColor(int x, int y);
    int getWidth();
    int getHeight();
    void load();
    void unload();
}
