import java.util.Scanner;

// Interface declaration
interface StackOperations {
    void push(int element);
    int pop();
    void display();
}

// Stack implementation
class MyStack implements StackOperations {
    private int[] stack;
    private int top;
    private int size;

    // Constructor to initialize stack
    MyStack(int size) {
        this.size = size;
        stack = new int[size];
        top = -1;
    }

    // Push operation
    public void push(int element) {
        if (top == size - 1) {
            System.out.println("Stack Overflow! Cannot push " + element);
        } else {
            stack[++top] = element;
            System.out.println(element + " pushed to stack.");
        }
    }

    // Pop operation
    public int pop() {
        if (top == -1) {
            System.out.println("Stack Underflow! Nothing to pop.");
            return -1;
        } else {
            int popped = stack[top--];
            System.out.println(popped + " popped from stack.");
            return popped;
        }
    }

    // Display stack contents
    public void display() {
        if (top == -1) {
            System.out.println("Stack is empty.");
        } else {
            System.out.println("Stack elements from top to bottom:");
            for (int i = top; i >= 0; i--) {
                System.out.println(stack[i]);
            }
        }
    }
}

// Test class with menu
public class StackTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initialize stack
        System.out.print("Enter the size of the stack: ");
        int size = scanner.nextInt();
        MyStack stack = new MyStack(size);

        int choice;
        do {
            System.out.println("\n--- Stack Operations Menu ---");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Display Stack");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter element to push: ");
                    int element = scanner.nextInt();
                    stack.push(element);
                    break;

                case 2:
                    stack.pop();
                    break;

                case 3:
                    stack.display();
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
