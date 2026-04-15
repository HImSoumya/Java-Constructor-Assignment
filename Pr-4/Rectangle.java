// 4. Write a Java program to demonstrate **constructor overloading** in a class `Rectangle` with two constructors:

//    * One to initialize length and breadth
//    * Another to initialize only one value (for square)

class Rectangle {
    double length;
    double breadth;
 
    Rectangle(double l, double b) {
        length = l;
        breadth = b;
    }
 
    Rectangle(double side) {
        length = side;
        breadth = side;
    }
 
    double area() {
        return length * breadth;
    }
 
    void display() {
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Area: " + area());
        System.out.println("-------------------");
    }

    public static void main(String[] args) {
        
        Rectangle r1 = new Rectangle(10, 5);
 
        Rectangle r2 = new Rectangle(7);
 
        r1.display();
        r2.display();
    }
}