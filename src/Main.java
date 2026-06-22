public class Main {
    public static void main() {
        TaskTracker tracker = new TaskTracker();

        System.out.println("--- Шаг 1: Проверка пустого трекера ---");
        tracker.printAllTasks();
        tracker.printStatistics();
        System.out.println();

        System.out.println("--- Шаг 2: Добавление новых задач ---");
        tracker.addTask("Запустить стирку");
        tracker.addTask("Приготовить покушать");
        tracker.addTask("Поработать");
        tracker.addTask("Полить цветы");
        tracker.addTask("Погулять с попсом");
        System.out.println();

        System.out.println("--- Шаг 3: Вывод списка всех задач ---");
        tracker.printAllTasks();
        System.out.println();

        System.out.println("--- Шаг 4: Поиск задач ---");
        tracker.findTaskByName("Приготовить покушать");
        tracker.findTaskByName("Прочесть 5 глав книги"); // Не должна быть найдена
        System.out.println();

        System.out.println("--- Шаг 5: Выполнение задачи по названию ---");
        tracker.completeTaskByName("Поработать");
        tracker.completeTaskByName("Погулять с попсом");
        System.out.println();

        System.out.println("--- Шаг 6: Повторный вывод списка задач ---");
        tracker.printAllTasks();
        System.out.println();

        System.out.println("--- Шаг 7: Вывод итоговой статистики ---");
        tracker.printStatistics();
    }
}
