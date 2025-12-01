package work3.task2;

/**
 * Фасад для управління складною підсистемою файлової системи.
 * Надає спрощений інтерфейс для створення та управління структурою.
 */
public class FileSystemFacade {
    private Directory root;

    /**
     * Створює стандартну підсистему з 3 файлів та 2 директорій
     */
    public void createStandardSubsystem() {
        System.out.println("=== СТВОРЕННЯ СТАНДАРТНОЇ ПІДСИСТЕМИ ===");

        // Створюємо кореневу директорію
        root = new DirectoryImpl("root");
        root.create("/root");

        // Створюємо 3 файли
        File file1 = new FileImpl("document.txt");
        File file2 = new FileImpl("image.png");
        File file3 = new FileImpl("data.csv");

        // Створюємо 2 директорії
        Directory docs = new DirectoryImpl("documents");
        Directory images = new DirectoryImpl("images");

        // Додаємо файли до директорій
        docs.addComponent(file1);
        docs.addComponent(file3);
        images.addComponent(file2);

        // Додаємо директорії до кореня
        root.addComponent(docs);
        root.addComponent(images);

        // Створюємо всі компоненти
        root.create();
        docs.create("/root/documents");
        images.create("/root/images");
        file1.create();
        file2.create();
        file3.create();

        System.out.println("=== ПІДСИСТЕМУ СТВОРЕНО ===\n");
    }

    /**
     * Видаляє всю підсистему
     */
    public void destroySubsystem() {
        System.out.println("=== ВИДАЛЕННЯ ПІДСИСТЕМИ ===");
        if (root != null) {
            root.destroy();
            root = null;
        }
        System.out.println("=== ПІДСИСТЕМУ ВИДАЛЕНО ===\n");
    }

    /**
     * Відображає структуру підсистеми
     */
    public void displayStructure() {
        System.out.println("=== СТРУКТУРА ФАЙЛОВОЇ СИСТЕМИ ===");
        if (root != null) {
            root.display("");
        } else {
            System.out.println("Підсистема не створена");
        }
        System.out.println();
    }

    /**
     * Демонструє роботу з файлами
     */
    public void demonstrateFileOperations() {
        System.out.println("=== ДЕМОНСТРАЦІЯ ОПЕРАЦІЙ З ФАЙЛАМИ ===");

        if (root != null) {
            // Отримуємо перший файл з першої директорії
            Directory docs = (Directory) root.getChildren().get(0);
            if (!docs.getChildren().isEmpty()) {
                File firstFile = (File) docs.getChildren().get(0);

                // Демонстрація операцій з файлом
                firstFile.open("/root/documents/document.txt", true);
                firstFile.close();
                firstFile.delete("/root/documents/document.txt");
            }
        }
        System.out.println();
    }

    /**
     * Демонструє зміну структури підсистеми
     */
    public void demonstrateStructureModification() {
        System.out.println("=== ЗМІНА СТРУКТУРИ ПІДСИСТЕМИ ===");

        if (root != null) {
            // Створюємо новий файл
            File newFile = new FileImpl("new_document.pdf");
            newFile.create();

            // Додаємо його до першої директорії
            Directory docs = (Directory) root.getChildren().get(0);
            docs.addComponent(newFile);

            System.out.println("Новий файл додано до структури");
            displayStructure();

            // Видаляємо файл
            docs.removeComponent(newFile);
            newFile.destroy();

            System.out.println("Файл видалено зі структури");
            displayStructure();
        }
        System.out.println();
    }
}
