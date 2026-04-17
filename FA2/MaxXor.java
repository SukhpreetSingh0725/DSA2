package FA2;
import java.util.*;
public class MaxXor {
    public static int maxXor(int A, int B) {
        int x = A ^ B;
        int result = 0;

        while (x > 0) {
            result = (result << 1) | 1;
            x = x >> 1;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();

        System.out.println(maxXor(A, B));

        sc.close();
    }
}
