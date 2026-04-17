package FA3;

import java.util.*;

public class rightbit {

    public static int rightmostSetBit(int n) {
        if (n == 0) return -1;

        int pos = 0;

        while ((n & 1) == 0) {
            n = n >> 1;
            pos++;
        }

        return pos;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            System.out.println(rightmostSetBit(n));
        }

        sc.close();
    }
}