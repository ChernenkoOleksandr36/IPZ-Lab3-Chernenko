package work3.task2;

import java.util.ArrayList;
import java.util.List;

/**
 * Конкретна реалізація директорії файлової системи.
 * Може містити як файли, так і інші директорії.
 */
public class DirectoryImpl implements Directory {
    private String name;
    private List<FileSystemComponent> children;
    private String currentPath;

    public DirectoryImpl(String name) {
        this.name = name;
        this.children = new ArrayList<>();
    }

    @Override
    public void create(String path) {
        this.currentPath = path;
        System.out.println("Метод create з параметром path=" + path);
        System.out.println("Директорія " + name + " створена за шляхом: " + path);
    }

    @Override
    public void rmdir(String path) {
        System.out.println("Метод rmdir з параметром path=" + path);
        // Спочатку видаляємо всі дочірні компоненти
        for (FileSystemComponent child : new ArrayList<>(children)) {
            child.destroy();
        }
        System.out.println("Директорія " + name + " видалена за шляхом: " + path);
    }

    @Override
    public void addComponent(FileSystemComponent component) {
        System.out.println("Метод addComponent для компонента: " + component.getName());
        children.add(component);
    }

    @Override
    public void removeComponent(FileSystemComponent component) {
        System.out.println("Метод removeComponent для компонента: " + component.getName());
        children.remove(component);
    }

    @Override
    public List<FileSystemComponent> getChildren() {
        return new ArrayList<>(children);
    }

    @Override
    public void create() {
        System.out.println("Метод create для директорії " + name);
        if (currentPath != null) {
            create(currentPath);
        } else {
            System.out.println("Директорія " + name + " створена");
        }
    }

    @Override
    public void destroy() {
        System.out.println("Метод destroy для директорії " + name);
        rmdir(currentPath != null ? currentPath : "/" + name);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "📁 " + name + "/");
        for (FileSystemComponent child : children) {
            child.display(indent + "  ");
        }
    }
}