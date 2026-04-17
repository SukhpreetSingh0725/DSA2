package FA2;

import java.util.*;

class Customer {
    private int id;
    private String name;
    private char gender;

    public Customer(int id, String name, char gender) {
        this.id = id;
        this.name = name;
        this.gender = gender;
    }

    public int getID() {
        return id;
    }

    public String getName() {
        return name;
    }

    public char getGender() {
        return gender;
    }

    public String toString() {
        return name + "(" + id + ")";
    }
}

class BankAccount {
    private int id;
    private Customer customer;
    private double balance;

    public BankAccount(int id, Customer customer, double balance) {
        this.id = id;
        this.customer = customer;
        this.balance = balance;
    }

    public int getID() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amt) {
        balance += amt;
    }

    public void withdraw(double amt) {
        if (balance >= amt) {
            balance -= amt;
            System.out.println(balance);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public String toString() {
        return customer.toString() + " balance=INR " + String.format("%.2f", balance);
    }
}

public class bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int cid = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        char gender = sc.next().charAt(0);

        int accId = sc.nextInt();
        double initialBalance = sc.nextDouble();
        double newBalance = sc.nextDouble();
        double depositAmt = sc.nextDouble();
        double withdraw1 = sc.nextDouble();
        double withdraw2 = sc.nextDouble();

        Customer c = new Customer(cid, name, gender);
        BankAccount acc = new BankAccount(accId, c, initialBalance);

        // Output
        System.out.println(c.getID());
        System.out.println(c.getName());
        System.out.println(c.getGender());
        System.out.println(c.toString());

        System.out.println(acc.getID());
        System.out.println(acc.getBalance());
        System.out.println(acc.toString());

        acc.setBalance(newBalance);
        System.out.println(acc.getBalance());

        acc.deposit(depositAmt);
        System.out.println(acc.getBalance());

        acc.withdraw(withdraw1); // already prints

        acc.withdraw(withdraw2); // already prints
    }
}
