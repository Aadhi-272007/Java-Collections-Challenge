import java.util.NoSuchElementException;
import java.util.Scanner;

/** Entry point: shows the main menu and routes to each collection demo. */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InputHandler input = new InputHandler(scanner);
        ArrayListManager arrayListManager = new ArrayListManager(input);
        HashMapManager hashMapManager = new HashMapManager(input);
        QueueManager queueManager = new QueueManager(input);

        try {
            int choice;
            do {
                System.out.println("\n===== Java Collections Challenge =====");
                System.out.println("1. ArrayList Operations");
                System.out.println("2. HashMap Operations");
                System.out.println("3. Queue Operations");
                System.out.println("4. Exit");
                choice = input.readInt("Enter your choice: ");
                switch (choice) {
                    case 1 -> arrayListManager.run();
                    case 2 -> hashMapManager.run();
                    case 3 -> queueManager.run();
                    case 4 -> System.out.println("Thank you for using the application. Goodbye!");
                    default -> System.out.println("Invalid choice. Please select 1-4.");
                }
            } while (choice != 4);
        } catch (NoSuchElementException e) {
            System.out.println("\nInput closed. Exiting application.");
        } finally {
            scanner.close();
        }
    }
}
