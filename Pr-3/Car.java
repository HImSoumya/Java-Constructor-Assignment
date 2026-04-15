// 3. Write a Java program to create a class `Car` with attributes `brand` and `price`. Initialize them using a constructor and create **three objects** to display their values.

class Car {
    String brand;
    double price;
 
    Car(String b, double p) {
        brand = b;
        price = p;
    }
 
    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println("-------------------");
    }

    public static void main(String[] args) { 
        Car c1 = new Car("Audi", 800000);
        Car c2 = new Car("Honda", 900000);
        Car c3 = new Car("BMW", 4500000);
 
        c1.display();
        c2.display();
        c3.display();
    }
}