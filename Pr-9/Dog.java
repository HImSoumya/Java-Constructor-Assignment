// 9. Write a Java program to demonstrate the use of **constructors in inheritance** with a base class `Animal` and a derived class `Dog`.
class Animal {
    String name;

    // Base class constructor
    Animal(String name) {
        this.name = name;
        System.out.println("Animal Constructor Called");
    }
}

class Dog extends Animal {
    String breed;

    // Derived class constructor
    Dog(String name, String breed) {
        super(name);  // calling base class constructor
        this.breed = breed;
        System.out.println("Dog Constructor Called");
    }

    // Method to display details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Breed: " + breed);
    }

    public static void main(String[] args) {
        Dog d1 = new Dog("Tommy", "Labrador");
        d1.display();
    }
}