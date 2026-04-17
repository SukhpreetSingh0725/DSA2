package FA3;

import java.util.*;

class BankAccount {
    private String name;
    private double balance;
    private int transactions;

    // Constructor
    public BankAccount(String name) {
        this.name = name;
        this.balance = 0.0;
        this.transactions = 0;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount >= 0 && amount <= 500) {
            balance += amount;
            transactions++;
        }
    }

    // Withdraw (not used here but included as per question)
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            transactions++;
        }
    }

    // Bank Fees
    public boolean bankFees(double fee) {
        double totalFee = 0;

        // calculate fees: fee + 2*fee + 3*fee + ... n*fee
        for (int i = 1; i <= transactions; i++) {
            totalFee += i * fee;
        }

       
        balance -= totalFee;

        if (balance > 0) {
            return true;
        } else {
            balance = 0.0;
            return false;
        }
    }
}

public class bankfee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        sc.nextLine();

        while (t-- > 0) {
            String name = sc.nextLine();

            BankAccount acc = new BankAccount(name);

            int n = sc.nextInt();

            for (int i = 0; i < n; i++) {
                double amt = sc.nextDouble();
                acc.deposit(amt);
            }

            double fee = sc.nextDouble();

            System.out.println(acc.bankFees(fee));
        }

        sc.close();
    }
}