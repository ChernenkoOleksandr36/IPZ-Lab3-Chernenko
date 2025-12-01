package work3.task2;

/**
 * Інтерфейс для роботи з файлами.
 * Визначає операції відкриття, закриття та видалення файлів.
 */
public interface File extends FileSystemComponent {
    /**
     * Відкриває файл за вказаним шляхом
     * @param path шлях до файлу
     * @param createIfNotExists створює файл, якщо він не існує
     */
    void open(String path, boolean createIfNotExists);

    /**
     * Закриває файл
     */
    void close();

    /**
     * Видаляє файл за вказаним шляхом
     * @param path шлях до файлу
     */
    void delete(String path);
}
