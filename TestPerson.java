class Person {
    String name;
    int age;
    String gender;

    // No-argument constructor (default values)
    Person() {
        this.name = "Unknown";
        this.age = 0;
        this.gender = "Not Specified";
    }

    // Parameterized constructor
    Person(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    // Copy constructor
    Person(Person p) {
        this.name = p.name;
        this.age = p.age;
        this.gender = p.gender;
    }

    // Method to display details
    void displayDetails() {
        System.out.println("Name   : " + name);
        System.out.println("Age    : " + age);
        System.out.println("Gender : " + gender);
        System.out.println("-----------------------");
    }
}

// Test class with main method
public class TestPerson {
    public static void main(String[] args) {
        // Using no-argument constructor
        Person person1 = new Person();
        System.out.println("Person 1 (Default Constructor):");
        person1.displayDetails();

        // Using parameterized constructor
        Person person2 = new Person("Shivajee", 22, "Male");
        System.out.println("Person 2 (Parameterized Constructor):");
        person2.displayDetails();

        // Using copy constructor
        Person person3 = new Person(person2);
        System.out.println("Person 3 (Copy Constructor):");
        person3.displayDetails();
    }
}
