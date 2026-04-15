// 8. Write a Java program to demonstrate **constructor chaining** using `this()` in a class `Person` with multiple constructors.

class Person {
    String name;
    int age;

    // Constructor 1: Default
    Person() {
        this("Unknown", 0);   
        System.out.println("Default Constructor Called");
    }
 
    Person(String name) {
        this(name, 18);   
        System.out.println("One-parameter Constructor Called");
    }
 
    Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Two-parameter Constructor Called");
    }
 
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("-------------------");
    }

    public static void main(String[] args) {
        Person p1 = new Person();           
        Person p2 = new Person("Soumya");  
        Person p3 = new Person("Rahul", 25);  

        p1.display();
        p2.display();
        p3.display();
    }
}