// 6. Write a Java program to create a class `Circle` where the constructor initializes the radius and methods calculate **area and circumference**.

class Circle {
    double radius;
 
    Circle(double r) {
        radius = r;
    }
 
    double area() {
        return Math.PI * radius * radius;
    }
 
    double circumference() {
        return 2 * Math.PI * radius;
    }
 
    void display() {
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + area());
        System.out.println("Circumference: " + circumference());
    }

    public static void main(String[] args) {
        Circle c1 = new Circle(7);

        c1.display();
    }
}