package work3.task2;

import java.util.List;

/**
 * Інтерфейс для роботи з директоріями.
 * Визначає операції створення та видалення директорій.
 */
public interface Directory extends FileSystemComponent {
    /**
     * Створює директорію за вказаним шляхом
     * @param path шлях до директорії
     */
    void create(String path);

    /**
     * Видаляє директорію за вказаним шляхом
     * @param path шлях до директорії
     */
    void rmdir(String path);

    /**
     * Додає компонент до директорії
     * @param component компонент файлової системи
     */
    void addComponent(FileSystemComponent component);

    /**
     * Видаляє компонент з директорії
     * @param component компонент файлової системи
     */
    void removeComponent(FileSystemComponent component);

    /**
     * Отримує список дочірніх компонентів
     * @return список компонентів
     */
    List<FileSystemComponent> getChildren();
}
