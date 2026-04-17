package FA6;

import java.util.*;

public class profit0 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            sum += arr[i];

            // case 1: from start
            if (sum == 0) {
                maxLen = i + 1;
            }

            // case 2: sum seen before
            if (map.containsKey(sum)) {
                int len = i - map.get(sum);
                maxLen = Math.max(maxLen, len);
            } else {
                map.put(sum, i); // store first occurrence
            }
        }

        System.out.println(maxLen);

        sc.close();
    }
}
