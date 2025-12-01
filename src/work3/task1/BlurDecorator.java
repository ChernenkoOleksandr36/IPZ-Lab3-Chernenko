package work3.task1;

public class BlurDecorator extends ImageDecorator {
    public BlurDecorator(Image image) {
        super(image);
    }

    @Override
    public int getPixelColor(int x, int y) {
        System.out.println("Застосування розмиття для пікселя (" + x + "," + y + ")");
        // Імітація розмиття (у спрощеному вигляді)
        int color = decoratedImage.getPixelColor(x, y);
        return (color & 0xFEFEFE) >> 1; // Спрощене "розмиття"
    }
}
