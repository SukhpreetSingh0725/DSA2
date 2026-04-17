package FA6;

import java.util.*;

public class givensum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        boolean found = false;

        for (int i = 0; i < n; i++) {
            sum += arr[i];

            // case 1: from index 0
            if (sum == target) {
                System.out.println("0 and " + i);
                found = true;
                break;
            }

            // case 2: check previous sum
            if (map.containsKey(sum - target)) {
                int start = map.get(sum - target) + 1;
                System.out.println(start + " and " + i);
                found = true;
                break;
            }

            // store first occurrence
            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }

        if (!found) {
            System.out.println(-1);
        }

        sc.close();
    }
}
