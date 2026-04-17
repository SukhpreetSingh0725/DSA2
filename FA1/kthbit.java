import java.util.*;

public class Kthbit {
    public static int kthBit(int n, int k) {
        return (n >> (k - 1)) & 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            System.out.println(kthBit(n, k));
        }
    }
}