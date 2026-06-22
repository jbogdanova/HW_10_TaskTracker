public class Task {
    private String title;
    private boolean isCompleted;

    // Конструктор создает новую невыполненную задачу
    public Task(String title) {
        this.title = title;
        this.isCompleted = false;
    }

    // Пометить задачу как выполненную
    public void markAsCompleted() {
        this.isCompleted = true;
    }

    // Получить статус (выполнена / нет)
    public boolean isCompleted() {
        return this.isCompleted;
    }

    // Получить название задачи
    public String getTitle() {
        return this.title;
    }

    // Вывести информацию о задаче
    @Override
    public String toString() {
        String statusIcon;
        if (this.isCompleted) {
            statusIcon = "x";
        } else {
            statusIcon = " ";
        }
        return "[" + statusIcon + "] " + this.title;
    }
}