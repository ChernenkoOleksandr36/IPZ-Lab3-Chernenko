package work3.task1;

public abstract class ImageDecorator implements Image {
    protected Image decoratedImage;

    public ImageDecorator(Image image) {
        this.decoratedImage = image;
    }

    @Override
    public void load() {
        decoratedImage.load();
    }

    @Override
    public void unload() {
        decoratedImage.unload();
    }

    @Override
    public int getWidth() {
        return decoratedImage.getWidth();
    }

    @Override
    public int getHeight() {
        return decoratedImage.getHeight();
    }
}
