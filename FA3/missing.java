package FA3;

import java.util.*;

public class missing {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int expectedSum = N * (N + 1) / 2;
        int actualSum = 0;

        for (int i = 0; i < N - 1; i++) {
            actualSum += sc.nextInt();
        }

        int missing = expectedSum - actualSum;

        System.out.println(missing);

        sc.close();
    }
}