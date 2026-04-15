// 1. Write a Java program to create a class `Student` with data members `name` and `age`. Initialize them using a **default constructor** and display the values.
class Student{
    String name;
    int age;

    Student(){
        name = "Soumya";
        age = 25;
    }

    void display(){
        System.out.println("Student Name: "+ name);
        System.out.println("Student Age: "+ age);
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display();
    }
}