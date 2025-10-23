import java.util.*;

class Account {
    String accNo;
    String name;
    double balance;

    Account(String accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amt) {
        balance += amt;
        System.out.println("Deposited: " + amt);
    }

    void withdraw(double amt) {
        if (amt > balance)
            System.out.println("Insufficient balance!");
        else {
            balance -= amt;
            System.out.println("Withdrawn: " + amt);
        }
    }

    void display() {
        System.out.println("Account: " + accNo + " | Name: " + name + " | Balance: " + balance);
    }
}

public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account a = new Account("101", "Ayushi", 5000);
        while (true) {
            System.out.println("\n1.Deposit\n2.Withdraw\n3.Display\n4.Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            switch (ch) {
                case 1 -> { System.out.print("Enter amount: "); a.deposit(sc.nextDouble()); }
                case 2 -> { System.out.print("Enter amount: "); a.withdraw(sc.nextDouble()); }
                case 3 -> a.display();
                case 4 -> System.exit(0);
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}