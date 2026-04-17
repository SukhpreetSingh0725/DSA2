package FA4;

import java.util.*;

// Base class
class Bill {
    protected int item_price;
    protected int quantity;

    // set bill details
    public void setBill(int item_price, int quantity) {
        this.item_price = item_price;
        this.quantity = quantity;
    }

    // calculate total bill
    public int totalBill() {
        return item_price * quantity;
    }
}

// Derived class
class Cash extends Bill {
    private int n2000, n500, n100, n50, n10;

    // set cash details
    public void setCash(int n2000, int n500, int n100, int n50, int n10) {
        this.n2000 = n2000;
        this.n500 = n500;
        this.n100 = n100;
        this.n50 = n50;
        this.n10 = n10;
    }

    // calculate total cash
    public int totalCash() {
        return (n2000 * 2000) + (n500 * 500) + (n100 * 100)
                + (n50 * 50) + (n10 * 10);
    }

    // display result
    public void display() {
        int bill = totalBill();
        int cash = totalCash();

        if (cash < bill) {
            System.out.println("Need to pay: " + (bill - cash));
        } else if (cash == bill) {
            System.out.println("Clear");
        } else {
            System.out.println("Extra: " + (cash - bill));
        }
    }
}

// Main class
public class billl {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int price = sc.nextInt();
        int qty = sc.nextInt();

        int n2000 = sc.nextInt();
        int n500 = sc.nextInt();
        int n100 = sc.nextInt();
        int n50 = sc.nextInt();
        int n10 = sc.nextInt();

        Cash obj = new Cash();

        obj.setBill(price, qty);
        obj.setCash(n2000, n500, n100, n50, n10);

        obj.display();

        sc.close();
    }
}
