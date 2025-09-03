import java.util.Scanner;

// Interface declaration
interface QueueOperations {
    void enqueue(int element);
    int dequeue();
    void display();
}

// Queue implementation
class MyQueue implements QueueOperations {
    private int[] queue;
    private int front;
    private int rear;
    private int size;

    // Constructor to initialize the queue
    MyQueue(int size) {
        this.size = size;
        queue = new int[size];
        front = -1;
        rear = -1;
    }

    // Enqueue operation
    public void enqueue(int element) {
        if (rear == size - 1) {
            System.out.println("Queue Overflow! Cannot enqueue " + element);
        } else {
            if (front == -1) front = 0;
            queue[++rear] = element;
            System.out.println(element + " enqueued into the queue.");
        }
    }

    // Dequeue operation
    public int dequeue() {
        if (front == -1 || front > rear) {
            System.out.println("Queue Underflow! Nothing to dequeue.");
            return -1;
        } else {
            int deleted = queue[front++];
            System.out.println(deleted + " dequeued from the queue.");
            return deleted;
        }
    }

    // Display queue contents
    public void display() {
        if (front == -1 || front > rear) {
            System.out.println("Queue is empty.");
        } else {
            System.out.println("Queue elements from front to rear:");
            for (int i = front; i <= rear; i++) {
                System.out.println(queue[i]);
            }
        }
    }
}

// Test class with menu
public class QueueTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initialize queue
        System.out.print("Enter the size of the queue: ");
        int size = scanner.nextInt();
        MyQueue queue = new MyQueue(size);

        int choice;
        do {
            System.out.println("\n--- Queue Operations Menu ---");
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Display Queue");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter element to enqueue: ");
                    int element = scanner.nextInt();
                    queue.enqueue(element);
                    break;

                case 2:
                    queue.dequeue();
                    break;

                case 3:
                    queue.display();
                    break;

                case 4:
                    System.out.println("Exiting the program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 4);

        scanner.close();
    }
}
