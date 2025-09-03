// Base class
class Point {
    Point() {
        System.out.println("Constructor of class: Point");
    }
}

// Line inherits from Point
class Line extends Point {
    Line() {
        System.out.println("Constructor of class: Line");
    }
}

// Rectangle inherits from Line
class Rectangle extends Line {
    Rectangle() {
        System.out.println("Constructor of class: Rectangle");
    }
}

// Cube inherits from Rectangle
class Cube extends Rectangle {
    Cube() {
        System.out.println("Constructor of class: Cube");
    }
}

// Test class with main method
public class Test {
    public static void main(String[] args) {
        System.out.println("Creating Cube object...");
        Cube cube = new Cube();
    }
}
