import java.util.*;

public class Rec2 {
    public static int T(int n) {
        if (n == 0) return 1;
        return T(n - 1) + 2 * n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            System.out.println(T(n));
        }
    }
}