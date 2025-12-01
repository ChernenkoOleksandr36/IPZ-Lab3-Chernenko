package work3.task2;

/**
 * Демонстраційний клас для тестування роботи файлової системи (Завдання 2)
 */
public class MainTask2 {
    public static void main(String[] args) {
        FileSystemFacade fileSystem = new FileSystemFacade();

        // 1. Створення підсистеми
        fileSystem.createStandardSubsystem();

        // 2. Відображення структури
        fileSystem.displayStructure();

        // 3. Демонстрація операцій з файлами
        fileSystem.demonstrateFileOperations();

        // 4. Демонстрація зміни структури
        fileSystem.demonstrateStructureModification();

        // 5. Видалення підсистеми
        fileSystem.destroySubsystem();

        // 6. Спроба відображення після видалення
        fileSystem.displayStructure();
    }
}
