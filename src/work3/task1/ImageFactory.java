package work3.task1;

import java.util.HashMap;
import java.util.Map;

public class ImageFactory {
    private static Map<String, Image> imageCache = new HashMap<>();

    private ImageFactory() {}

    public static Image getImage(String filename, int width, int height) {
        String key = filename + "_" + width + "x" + height;

        if (!imageCache.containsKey(key)) {
            System.out.println("Створення нового проксі для: " + filename);
            imageCache.put(key, new ImageProxy(filename, width, height));
        } else {
            System.out.println("Використання кешованого зображення: " + filename);
        }

        return imageCache.get(key);
    }

    public static void clearCache() {
        System.out.println("Очищення кешу зображень");
        imageCache.clear();
    }

    public static int getCacheSize() {
        return imageCache.size();
    }
}
