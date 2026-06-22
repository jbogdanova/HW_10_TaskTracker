import java.util.ArrayList;
import java.util.List;

public class TaskTracker {
    private List<Task> tasks = new ArrayList<>();

    // Добавить новую задачу в список
    public void addTask(String title) {
        if (title == null || title.trim().isEmpty()) {
            System.out.println("Ошибка: Название задачи не может быть пустым!");
            return;
        }
        Task newTask = new Task(title);
        tasks.add(newTask);
        System.out.println("Задача \"" + title + "\" успешно добавлена.");
    }

    // Вывести все задачи
    public void printAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Список задач пуст.");
            return;
        }
        System.out.println("=== Список всех задач ===");
        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);
            System.out.println(task.toString());
        }
    }

    // Найти задачу по названию
    public void findTaskByName(String title) {
        Task foundTask = null;

        for (int i = 0; i < tasks.size(); i++) {
            Task currentTask = tasks.get(i);
            // Сравниваем имена без учета регистра и пробелов по краям
            if (currentTask.getTitle().equalsIgnoreCase(title.trim())) {
                foundTask = currentTask;
                break;
            }
        }

        if (foundTask != null) {
            System.out.println("Результат поиска: " + foundTask.toString());
        } else {
            System.out.println("Задача не найдена");
        }
    }

    // Пометить задачу как сделанную (по имени)
    public void completeTaskByName(String title) {
        boolean isFound = false;

        for (int i = 0; i < tasks.size(); i++) {
            Task currentTask = tasks.get(i);
            if (currentTask.getTitle().equalsIgnoreCase(title.trim())) {
                currentTask.markAsCompleted();
                System.out.println("Задача \"" + title + "\" отмечена как выполненная.");
                isFound = true;
                break;
            }
        }

        if (!isFound) {
            System.out.println("Не удалось выполнить: задача \"" + title + "\" не найдена");
        }
    }

    // Вывести статистику по задачам
    public void printStatistics() {
        int total = tasks.size();
        int completedCount = 0;

        for (int i = 0; i < tasks.size(); i++) {
            Task currentTask = tasks.get(i);
            if (currentTask.isCompleted()) {
                completedCount++;
            }
        }

        int openCount = total - completedCount;

        System.out.println("Всего задач: " + total + " Выполнено: " + completedCount + " Открыто: " + openCount);
    }
}
