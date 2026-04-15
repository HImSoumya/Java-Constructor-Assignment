// 7. Write a Java program to create a class `Counter` that uses a **static variable** to count the number of objects created using a constructor.

class Counter{
    static int count = 0;

    Counter(){
        System.out.println("Object Created...");
        count++;
    }

    void display_count(){
        System.out.println("Till Now Total "+count+" Objects are created");
    }

    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();
        Counter c4 = new Counter();
        Counter c5 = new Counter();

        System.err.println("Total object created: "+Counter.count);
    }
}