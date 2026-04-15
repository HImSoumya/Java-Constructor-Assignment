// 10. Write a Java program to create a class `BankAccount` with account details initialized through a constructor and methods for **deposit and withdrawal**, then display the final balance.

class BankAccount {
    String accountHolder;
    int accountNumber;
    double balance;

    
    BankAccount(String name, int accNo, double bal) {
        accountHolder = name;
        accountNumber = accNo;
        balance = bal;
    }

   
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

   
    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    
    void display() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Final Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount b1 = new BankAccount("Soumya", 12345, 10000);

        b1.deposit(5000);      
        b1.withdraw(3000);    

        b1.display();        
    }
}