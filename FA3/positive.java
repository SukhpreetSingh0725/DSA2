package FA3;

import java.util.*;

// Custom Exception Class
class CustomException extends Exception {
    private String message;

    public CustomException(String msg) {
        this.message = msg;
    }

    public String getMessage() {
        return message;
    }
}

public class positive{
    public static long power(int num, int exp) throws CustomException {
        if (num < 0 || exp < 0) {
            throw new CustomException("Negative numbers not allowed");
        }
        if (num == 0 && exp == 0) {
            throw new CustomException("Both can never be zero");
        }
        long result = 1;
        for (int i = 0; i < exp; i++) {
            result *= num;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int exp = sc.nextInt();
        try {
            System.out.println(power(num, exp));
        } catch (CustomException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
