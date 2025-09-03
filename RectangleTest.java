class Rectangle {
    double length;
    double breadth;

    // Zero-argument constructor (default values 5.0)
    Rectangle() {
        this.length = 5.0;
        this.breadth = 5.0;
    }

    // One-argument constructor (length = breadth)
    Rectangle(double side) {
        this.length = side;
        this.breadth = side;
    }

    // Two-argument constructor
    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    // Method to calculate area
    double area() {
        return length * breadth;
    }

    // Method to calculate perimeter
    double perimeter() {
        return 2 * (length + breadth);
    }
}

// Main class to test the Rectangle class
public class RectangleTest {
    public static void main(String[] args) {
        // Object using zero-argument constructor
        Rectangle rect1 = new Rectangle();
        System.out.println("Rectangle 1 (Default 5.0 x 5.0):");
        System.out.println("Area: " + rect1.area());
        System.out.println("Perimeter: " + rect1.perimeter());

        // Object using one-argument constructor
        Rectangle rect2 = new Rectangle(8.0);
        System.out.println("\nRectangle 2 (Square 8.0 x 8.0):");
        System.out.println("Area: " + rect2.area());
        System.out.println("Perimeter: " + rect2.perimeter());

        // Object using two-argument constructor
        Rectangle rect3 = new Rectangle(10.0, 6.0);
        System.out.println("\nRectangle 3 (10.0 x 6.0):");
        System.out.println("Area: " + rect3.area());
        System.out.println("Perimeter: " + rect3.perimeter());
    }
}
