package FA2;

import java.util.*;

class Customer {
    private int id;
    private String name;
    private int discount;

    public Customer(int id, String name, int discount) {
        this.id = id;
        this.name = name;
        this.discount = discount;
    }

    public int getID() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getDiscount() {
        return discount;
    }

    public void setDiscount(int disc) {
        this.discount = disc;
    }

    public String toString() {
        return name + "(" + id + ")";
    }
}

class Bill {
    private int id;
    private Customer customer;
    private double amount;

    public Bill(int id, Customer customer, double amount) {
        this.id = id;
        this.customer = customer;
        this.amount = amount;
    }

    public int getID() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer c1) {
        this.customer = c1;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amt) {
        this.amount = amt;
    }

    public int getCustomerID() {
        return customer.getID();
    }

    public String getCustomerName() {
        return customer.getName();
    }

    public int getCustomerDiscount() {
        return customer.getDiscount();
    }

    public double getFinalAmt() {
        double discount = (amount * customer.getDiscount()) / 100.0;
        return amount - discount;
    }
}

public class bill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int cid = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        int initialDiscount = sc.nextInt();
        int updatedDiscount = sc.nextInt();

        int billId = sc.nextInt();
        double initialAmt = sc.nextDouble();
        double updatedAmt = sc.nextDouble();

        Customer c = new Customer(cid, name, initialDiscount);
        c.setDiscount(updatedDiscount);

        Bill b = new Bill(billId, c, initialAmt);
        b.setAmount(updatedAmt);

        // Output
        System.out.println(c.getID());
        System.out.println(c.getName());
        System.out.println(c.getDiscount());
        System.out.println(c.toString());

        System.out.println(b.getID());
        System.out.println(String.format("%.1f", b.getAmount()));

        System.out.println(b.getCustomerName());
        System.out.println(b.getCustomerDiscount());

        System.out.println(String.format("%.1f", b.getFinalAmt()));
    }
}