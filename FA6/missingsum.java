package FA6;

import java.util.*;

public class missingsum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int m = sc.nextInt();
            int n = sc.nextInt();

            long sumA = 0;
            long sumB = 0;

            // first array
            for (int i = 0; i < m; i++) {
                sumA += sc.nextInt();
            }

            // second array
            for (int i = 0; i < n; i++) {
                sumB += sc.nextInt();
            }

            System.out.println(sumA - sumB);
        }

        sc.close();
    }
}
