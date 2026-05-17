package FA10;

import java.util.*;

public class nge {

    public static long collectData(int[] height, int n) {

        Stack<Integer> st = new Stack<>();
        long sum = 0;

        // Traverse from right to left
        for (int i = n - 1; i >= 0; i--) {

            // Remove smaller or equal elements
            while (!st.isEmpty() && st.peek() <= height[i]) {
                st.pop();
            }

            // Next greater element
            if (st.isEmpty()) {
                sum += -1;
            } else {
                sum += st.peek();
            }

            // Push current building
            st.push(height[i]);
        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] height = new int[n];

        for (int i = 0; i < n; i++) {
            height[i] = sc.nextInt();
        }

        System.out.println(collectData(height, n));
    }
}
