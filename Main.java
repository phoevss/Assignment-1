// Student Class
class Student {
    String studentID;
    String name;
    String course;

    public Student(String studentID, String name, String course) {
        this.studentID = studentID;
        this.name = name;
        this.course = course;
    }

    public void displayInfo() {
        System.out.println("Student ID: " + studentID);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println(); // space between students
    }
}

// BankAccount Class
class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposit Successful!");
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal Successful!");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void displayBalance() {
        System.out.printf("Current Balance: %.2f%n", balance);
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        // Create two students
        Student student1 = new Student("2023001", "Maria Santos", "BS Computer Science");
        Student student2 = new Student("2023002", "Juan Dela Cruz", "BS Information Technology");

        // Display student info
        student1.displayInfo();
        student2.displayInfo();

        // Create BankAccount
        BankAccount account = new BankAccount("123456", "Maria Santos", 4000.00);

        // Deposit and withdraw
        account.deposit(1000.00);
        account.withdraw(500.00);

        // Display updated balance
        account.displayBalance();
    }
}
