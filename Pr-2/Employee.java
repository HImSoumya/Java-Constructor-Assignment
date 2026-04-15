// 2. Write a Java program to create a class `Employee` with `id`, `name`, and `salary`. Use a **parameterized constructor** to initialize and display the details.

class Employee{
    int id;
    String name;
    double salary;

    Employee(int i, String n, double s){
        id = i;
        name = n;
        salary = s;
    }

    void display(){
        System.out.println("--------Employee Details--------");
        System.out.println("Id: "+id);
        System.out.println("Name: "+name);
        System.out.println("Salary: "+salary);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee(101,"Soumya RB",55689.50);
        Employee e2 = new Employee(101,"Ritik G",65689.50);
        Employee e3 = new Employee(101,"Abhilash L",85689.50);
    
        e1.display();
        e2.display();
        e3.display();
    }
}