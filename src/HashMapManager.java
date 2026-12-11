import java.util.HashMap;
import java.util.Map;

/** Student record manager that demonstrates HashMap operations. */
public class HashMapManager {
    private final HashMap<Integer, String> students = new HashMap<>();
    private final InputHandler input;

    public HashMapManager(InputHandler input) {
        this.input = input;
    }

    public void run() {
        int choice;
        do {
            System.out.println("\n--- HashMap Operations (Student Records) ---");
            System.out.println("1. Insert Student");
            System.out.println("2. Retrieve Student by ID");
            System.out.println("3. Update Student Name");
            System.out.println("4. Check if ID Exists");
            System.out.println("5. Display All Students");
            System.out.println("6. Back to Main Menu");
            choice = input.readInt("Enter your choice: ");
            switch (choice) {
                case 1 -> insertStudent();
                case 2 -> retrieveStudent();
                case 3 -> updateStudent();
                case 4 -> checkId();
                case 5 -> displayStudents();
                case 6 -> System.out.println("Returning to main menu...");
                default -> System.out.println("Invalid choice. Please select 1-6.");
            }
        } while (choice != 6);
    }

    private void insertStudent() {
        int id = readValidId();
        // Duplicate keys would silently overwrite, so reject them explicitly
        if (students.containsKey(id)) {
            System.out.println("ID " + id + " already exists. Use update instead.");
            return;
        }
        String name = input.readString("Enter student name: ");
        students.put(id, name);
        System.out.println("Student added successfully.");
    }

    private void retrieveStudent() {
        int id = readValidId();
        String name = students.get(id);
        if (name == null) {
            System.out.println("No student found with ID " + id + ".");
        } else {
            System.out.println("ID " + id + " -> " + name);
        }
    }

    private void updateStudent() {
        int id = readValidId();
        if (!students.containsKey(id)) {
            System.out.println("No student found with ID " + id + ".");
            return;
        }
        String name = input.readString("Enter new name: ");
        students.put(id, name);
        System.out.println("Student updated successfully.");
    }

    private void checkId() {
        int id = readValidId();
        System.out.println(students.containsKey(id)
                ? "ID " + id + " exists."
                : "ID " + id + " does not exist.");
    }

    private void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }
        System.out.println("Student Records:");
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " | Name: " + entry.getValue());
        }
    }

    private int readValidId() {
        int id = input.readInt("Enter student ID (positive number): ");
        while (id <= 0) {
            System.out.println("ID must be a positive number.");
            id = input.readInt("Enter student ID (positive number): ");
        }
        return id;
    }
}
