package work3.task1;

public class InvertColorDecorator extends ImageDecorator {
    public InvertColorDecorator(Image image) {
        super(image);
    }

    @Override
    public int getPixelColor(int x, int y) {
        int originalColor = decoratedImage.getPixelColor(x, y);
        System.out.println("Застосування інвертування кольору для пікселя (" + x + "," + y + ")");
        // Інвертування кольору (проста імітація)
        return ~originalColor & 0xFFFFFF;
    }
}
