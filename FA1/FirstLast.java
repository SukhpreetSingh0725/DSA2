import java.util.*;
public class FirstLast {
    public static int firstDigit(int n) {
        if (n < 10) return n;
        return firstDigit(n / 10);
    }

    public static int sumFirstLast(int n) {
        int last = n % 10;
        int first = firstDigit(n);
        return first + last;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(sumFirstLast(n));
    }
}