// 5. Write a Java program to implement a **copy constructor** in a class `Book` that copies data from one object to another.

class Book {
    String name;
    String author;

    Book(String n, String a) {
        name = n;
        author = a;
    }

    Book(Book b) {
        name = b.name;
        author = b.author;
    }

    void display() {
        System.out.println("Book Name: " + name);
        System.out.println("Author Name: " + author);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {
        Book b1 = new Book("The Power of Your Subconsciousmind", "Joseph Murphy");
        Book b2 = new Book(b1);

        b1.display();
        b2.display();

    }
}