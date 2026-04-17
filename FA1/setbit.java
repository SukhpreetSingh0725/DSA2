import java.util.*;

public class setbit {
    public static int countBits(int n) {
        if (n == 0) return 0;
        return (n % 2) + countBits(n / 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            System.out.println(countBits(n));
        }
    }
}