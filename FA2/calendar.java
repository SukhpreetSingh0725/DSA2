package FA2;

import java.util.*;

// Custom Exception (already given in question, but included for clarity)
class MyException extends Exception {
    public MyException(String message) {
        super(message);
    }
}

class MyCalculator {

    public long power(int n, int p) throws MyException {
        if (n < 0 || p < 0) {
            throw new MyException("n or p should not be negative");
        }
        if (n == 0 && p == 0) {
            throw new MyException("n and p should not be zero");
        }
        return (long) Math.pow(n, p);
    }
}

public class calendar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        MyCalculator calc = new MyCalculator();

        while (t-- > 0) {
            int n = sc.nextInt();
            int p = sc.nextInt();

            try {
                System.out.println(calc.power(n, p));
            } catch (MyException e) {
                System.out.println(e.getMessage());
            }
        }

        sc.close();
    }
}
