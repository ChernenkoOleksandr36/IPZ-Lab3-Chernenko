package work3.task1;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ДЕМОНСТРАЦІЯ РОБОТИ СИСТЕМИ ===");

        // 1. Завантаження зображення та отримання кольору точки
        System.out.println("1. Завантаження зображення та отримання кольору точки:");
        Image image1 = ImageFactory.getImage("nature.jpg", 1920, 1080);
        int color1 = image1.getPixelColor(100, 200);
        System.out.println("Колір пікселя (100,200): " + Integer.toHexString(color1) + "\n");

        // 2. Повторне звернення до того ж зображення з використанням кешу
        System.out.println("2. Повторне звернення до того ж зображення:");
        Image image2 = ImageFactory.getImage("nature.jpg", 1920, 1080);
        int color2 = image2.getPixelColor(150, 250);
        System.out.println("Колір пікселя (150,250): " + Integer.toHexString(color2) + "\n");

        // 3. Комбіноване використання кешування та обробки зображення
        System.out.println("3. Комбіноване використання кешування та обробки:");
        Image processedImage = new BlurDecorator(
                new InvertColorDecorator(
                        ImageFactory.getImage("nature.jpg", 1920, 1080)
                )
        );
        int processedColor = processedImage.getPixelColor(300, 400);
        System.out.println("Оброблений колір пікселя (300,400): " + Integer.toHexString(processedColor) + "\n");

        // 4. Робота з іншим зображенням
        System.out.println("4. Робота з іншим зображенням:");
        Image image3 = ImageFactory.getImage("portrait.png", 800, 600);
        int color3 = image3.getPixelColor(50, 75);
        System.out.println("Колір пікселя (50,75): " + Integer.toHexString(color3) + "\n");

        // Статистика
        System.out.println("=== СТАТИСТИКА ===");
        System.out.println("Розмір кешу зображень: " + ImageFactory.getCacheSize());
    }
}
