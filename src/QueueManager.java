import java.util.LinkedList;
import java.util.Queue;

/** Customer service token manager that demonstrates Queue (FIFO) operations. */
public class QueueManager {
    private final Queue<String> queue = new LinkedList<>();
    private final InputHandler input;
    private int nextToken = 1;

    public QueueManager(InputHandler input) {
        this.input = input;
    }

    public void run() {
        int choice;
        do {
            System.out.println("\n--- Queue Operations (Customer Tokens) ---");
            System.out.println("1. Add Customer to Queue");
            System.out.println("2. Serve Next Customer");
            System.out.println("3. Peek Front of Queue");
            System.out.println("4. Display Queue");
            System.out.println("5. Back to Main Menu");
            choice = input.readInt("Enter your choice: ");
            switch (choice) {
                case 1 -> addCustomer();
                case 2 -> serveCustomer();
                case 3 -> peekFront();
                case 4 -> displayQueue();
                case 5 -> System.out.println("Returning to main menu...");
                default -> System.out.println("Invalid choice. Please select 1-5.");
            }
        } while (choice != 5);
    }

    private void addCustomer() {
        String name = input.readString("Enter customer name: ");
        String entry = String.format("Token %03d - %s", nextToken++, name);
        queue.add(entry);
        System.out.println("Added to queue: " + entry);
    }

    private void serveCustomer() {
        // poll() returns null on an empty queue instead of throwing
        String served = queue.poll();
        if (served == null) {
            System.out.println("Queue is empty. No customer to serve.");
        } else {
            System.out.println("Now serving: " + served);
        }
    }

    private void peekFront() {
        String front = queue.peek();
        if (front == null) {
            System.out.println("Queue is empty.");
        } else {
            System.out.println("Next in line: " + front);
        }
    }

    private void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        System.out.println("Current Queue (front to back):");
        int position = 1;
        for (String entry : queue) {
            System.out.println(position++ + ". " + entry);
        }
    }
}
