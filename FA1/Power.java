import java.util.*;

public class Power {
    public static int power(int base, int exp) {
        if (exp < 0) {
            throw new IllegalArgumentException("Negative exponent not allowed");
        }
        if (exp == 0) return 1;
        return base * power(base, exp - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int base = sc.nextInt();
            int exp = sc.nextInt();

            try {
                System.out.println(power(base, exp));
            } catch (Exception e) {
                System.out.println("Negative exponent not allowed");
            }
        }
    }
}