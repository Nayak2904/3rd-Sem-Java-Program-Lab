import java.util.Scanner;

class Room {
    double length;
    double breadth;
    double height;
    double floor_area;
    double wall_area;
    int no_of_fans;
    int no_of_windows;
    int no_of_doors;

    // Constructor to take input and compute floor_area and wall_area
    Room(double length, double breadth, double height, int no_of_fans, int no_of_windows, int no_of_doors) {
        this.length = length;
        this.breadth = breadth;
        this.height = height;
        this.no_of_fans = no_of_fans;
        this.no_of_windows = no_of_windows;
        this.no_of_doors = no_of_doors;

        // Calculate floor area
        floor_area = length * breadth;

        // Total wall area = 2*(L×H) + 2*(B×H)
        double total_wall_area = 2 * (length * height) + 2 * (breadth * height);

        // Assuming 20% occupied by doors and windows
        wall_area = total_wall_area * 0.8;
    }

    // Method to display room details
    void displayDetails() {
        System.out.println("\n--- Room Details ---");
        System.out.println("Length: " + length + " m");
        System.out.println("Breadth: " + breadth + " m");
        System.out.println("Height: " + height + " m");
        System.out.println("Number of fans: " + no_of_fans);
        System.out.println("Number of windows: " + no_of_windows);
        System.out.println("Number of doors: " + no_of_doors);
        System.out.println("Floor Area: " + floor_area + " sq.m");
        System.out.println("Usable Wall Area (after 20% deduction): " + wall_area + " sq.m");
    }
}

public class RoomTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter room length (in meters): ");
        double length = scanner.nextDouble();

        System.out.print("Enter room breadth (in meters): ");
        double breadth = scanner.nextDouble();

        System.out.print("Enter room height (in meters): ");
        double height = scanner.nextDouble();

        System.out.print("Enter number of fans: ");
        int fans = scanner.nextInt();

        System.out.print("Enter number of windows: ");
        int windows = scanner.nextInt();

        System.out.print("Enter number of doors: ");
        int doors = scanner.nextInt();

        // Create Room object
        Room room = new Room(length, breadth, height, fans, windows, doors);

        // Display room details
        room.displayDetails();

        scanner.close();
    }
}
