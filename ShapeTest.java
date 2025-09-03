// Abstract class Shape
abstract class Shape {
    abstract void calc_area();
    abstract void calc_volume();
}

// Sphere class
class Sphere extends Shape {
    double radius;

    Sphere(double radius) {
        this.radius = radius;
    }

    void calc_area() {
        double area = 4 * Math.PI * radius * radius;
        System.out.println("Sphere Surface Area: " + area);
    }

    void calc_volume() {
        double volume = (4.0 / 3.0) * Math.PI * radius * radius * radius;
        System.out.println("Sphere Volume: " + volume);
    }
}

// Cone class
class Cone extends Shape {
    double radius, height;

    Cone(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    void calc_area() {
        double slantHeight = Math.sqrt(radius * radius + height * height);
        double area = Math.PI * radius * (radius + slantHeight);
        System.out.println("Cone Surface Area: " + area);
    }

    void calc_volume() {
        double volume = (1.0 / 3.0) * Math.PI * radius * radius * height;
        System.out.println("Cone Volume: " + volume);
    }
}

// Cylinder class
class Cylinder extends Shape {
    double radius, height;

    Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    void calc_area() {
        double area = 2 * Math.PI * radius * (radius + height);
        System.out.println("Cylinder Surface Area: " + area);
    }

    void calc_volume() {
        double volume = Math.PI * radius * radius * height;
        System.out.println("Cylinder Volume: " + volume);
    }
}

// Box class
class Box extends Shape {
    double length, breadth, height;

    Box(double length, double breadth, double height) {
        this.length = length;
        this.breadth = breadth;
        this.height = height;
    }

    void calc_area() {
        double area = 2 * (length * breadth + breadth * height + height * length);
        System.out.println("Box Surface Area: " + area);
    }

    void calc_volume() {
        double volume = length * breadth * height;
        System.out.println("Box Volume: " + volume);
    }
}

// Test class with main method
public class ShapeTest {
    public static void main(String[] args) {
        System.out.println("== Sphere ==");
        Shape sphere = new Sphere(5.0);
        sphere.calc_area();
        sphere.calc_volume();

        System.out.println("\n== Cone ==");
        Shape cone = new Cone(3.0, 4.0);
        cone.calc_area();
        cone.calc_volume();

        System.out.println("\n== Cylinder ==");
        Shape cylinder = new Cylinder(3.0, 7.0);
        cylinder.calc_area();
        cylinder.calc_volume();

        System.out.println("\n== Box ==");
        Shape box = new Box(2.0, 3.0, 4.0);
        box.calc_area();
        box.calc_volume();
    }
}
