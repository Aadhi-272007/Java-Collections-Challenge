import java.util.ArrayList;

/** Task list manager that demonstrates ArrayList operations. */
public class ArrayListManager {
    private final ArrayList<String> tasks = new ArrayList<>();
    private final InputHandler input;

    public ArrayListManager(InputHandler input) {
        this.input = input;
    }

    public void run() {
        int choice;
        do {
            System.out.println("\n--- ArrayList Operations (Task List) ---");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. Update Task");
            System.out.println("4. Search Task");
            System.out.println("5. Display All Tasks");
            System.out.println("6. Back to Main Menu");
            choice = input.readInt("Enter your choice: ");
            switch (choice) {
                case 1 -> addTask();
                case 2 -> removeTask();
                case 3 -> updateTask();
                case 4 -> searchTask();
                case 5 -> displayTasks();
                case 6 -> System.out.println("Returning to main menu...");
                default -> System.out.println("Invalid choice. Please select 1-6.");
            }
        } while (choice != 6);
    }

    private void addTask() {
        String task = input.readString("Enter task name: ");
        tasks.add(task);
        System.out.println("Task added successfully.");
    }

    private void removeTask() {
        if (isEmpty()) {
            return;
        }
        displayTasks();
        int index = input.readInt("Enter task number to remove: ") - 1;
        if (!isValidIndex(index)) {
            return;
        }
        String removed = tasks.remove(index);
        System.out.println("Removed task: " + removed);
    }

    private void updateTask() {
        if (isEmpty()) {
            return;
        }
        displayTasks();
        int index = input.readInt("Enter task number to update: ") - 1;
        if (!isValidIndex(index)) {
            return;
        }
        String newName = input.readString("Enter new task name: ");
        tasks.set(index, newName);
        System.out.println("Task updated successfully.");
    }

    private void searchTask() {
        if (isEmpty()) {
            return;
        }
        String keyword = input.readString("Enter keyword to search: ").toLowerCase();
        boolean found = false;
        // Case-insensitive partial match; prints every matching task
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).toLowerCase().contains(keyword)) {
                System.out.println((i + 1) + ". " + tasks.get(i));
                found = true;
            }
        }
        if (!found) {
            System.out.println("No task found matching '" + keyword + "'.");
        }
    }

    private void displayTasks() {
        if (isEmpty()) {
            return;
        }
        System.out.println("Tasks:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    private boolean isEmpty() {
        if (tasks.isEmpty()) {
            System.out.println("The task list is empty.");
            return true;
        }
        return false;
    }

    private boolean isValidIndex(int index) {
        if (index < 0 || index >= tasks.size()) {
            System.out.println("Invalid task number.");
            return false;
        }
        return true;
    }
}
