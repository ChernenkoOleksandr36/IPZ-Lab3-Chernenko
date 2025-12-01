package work3.task2;

/**
 * Конкретна реалізація файлу файлової системи.
 * Імітує роботу з файлами через файлову систему.
 */
public class FileImpl implements File {
    private String name;
    private boolean isOpen = false;
    private String currentPath;

    public FileImpl(String name) {
        this.name = name;
    }

    @Override
    public void open(String path, boolean createIfNotExists) {
        this.currentPath = path;
        if (createIfNotExists) {
            System.out.println("Метод open з параметрами path=" + path + " createIfNotExists=" + createIfNotExists);
            System.out.println("Файл " + name + " створено/обрізано за шляхом: " + path);
        } else {
            System.out.println("Метод open з параметрами path=" + path + " createIfNotExists=" + createIfNotExists);
            System.out.println("Файл " + name + " відкрито за шляхом: " + path);
        }
        isOpen = true;
    }

    @Override
    public void close() {
        System.out.println("Метод close для файлу " + name);
        if (isOpen) {
            System.out.println("Файл " + name + " закрито");
            isOpen = false;
        }
    }

    @Override
    public void delete(String path) {
        System.out.println("Метод delete з параметром path=" + path);
        System.out.println("Файл " + name + " видалено за шляхом: " + path);
        isOpen = false;
    }

    @Override
    public void create() {
        System.out.println("Метод create для файлу " + name);
        System.out.println("Файл " + name + " створено");
    }

    @Override
    public void destroy() {
        System.out.println("Метод destroy для файлу " + name);
        if (isOpen) {
            close();
        }
        System.out.println("Файл " + name + " повністю видалено");
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "📄 " + name + (isOpen ? " (відкрито)" : " (закрито)"));
    }
}