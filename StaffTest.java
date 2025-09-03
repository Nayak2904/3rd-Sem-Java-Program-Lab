import java.util.Scanner;

// Abstract base class
abstract class Staff {
    String name;
    String address;

    Staff(String name, String address) {
        this.name = name;
        this.address = address;
    }

    abstract void displayDetails();
}

// FullTimeStaff subclass
class FullTimeStaff extends Staff {
    String department;
    int salary;

    FullTimeStaff(String name, String address, String department, int salary) {
        super(name, address);
        this.department = department;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("---- Full-Time Staff ----");
        System.out.println("Name       : " + name);
        System.out.println("Address    : " + address);
        System.out.println("Department : " + department);
        System.out.println("Salary     : ₹" + salary);
        System.out.println("--------------------------");
    }
}

// PartTimeStaff subclass
class PartTimeStaff extends Staff {
    int numberOfHours;
    int ratePerHour;

    PartTimeStaff(String name, String address, int numberOfHours, int ratePerHour) {
        super(name, address);
        this.numberOfHours = numberOfHours;
        this.ratePerHour = ratePerHour;
    }

    void displayDetails() {
        System.out.println("---- Part-Time Staff ----");
        System.out.println("Name          : " + name);
        System.out.println("Address       : " + address);
        System.out.println("Hours Worked  : " + numberOfHours);
        System.out.println("Rate/Hour     : ₹" + ratePerHour);
        System.out.println("Total Pay     : ₹" + (numberOfHours * ratePerHour));
        System.out.println("--------------------------");
    }
}

// Main class
public class StaffTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of staff members: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // consume newline

        Staff[] staffArray = new Staff[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for staff member " + (i + 1));
            System.out.print("Enter staff type (1 for Full-Time, 2 for Part-Time): ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            System.out.print("Enter name: ");
            String name = scanner.nextLine();
            System.out.print("Enter address: ");
            String address = scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter department: ");
                String department = scanner.nextLine();
                System.out.print("Enter salary: ");
                int salary = scanner.nextInt();
                scanner.nextLine(); // consume newline

                staffArray[i] = new FullTimeStaff(name, address, department, salary);
            } else if (choice == 2) {
                System.out.print("Enter number of hours: ");
                int hours = scanner.nextInt();
                System.out.print("Enter rate per hour: ");
                int rate = scanner.nextInt();
                scanner.nextLine(); // consume newline

                staffArray[i] = new PartTimeStaff(name, address, hours, rate);
            } else {
                System.out.println("Invalid choice. Skipping this entry.");
                i--; // retry this index
            }
        }

        // Display all Full-Time Staff
        System.out.println("\n====== Full-Time Staff Members ======");
        for (Staff staff : staffArray) {
            if (staff instanceof FullTimeStaff) {
                staff.displayDetails();
            }
        }

        // Display all Part-Time Staff
        System.out.println("\n====== Part-Time Staff Members ======");
        for (Staff staff : staffArray) {
            if (staff instanceof PartTimeStaff) {
                staff.displayDetails();
            }
        }

        scanner.close();
    }
}
