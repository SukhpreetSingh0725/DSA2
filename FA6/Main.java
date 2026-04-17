package FA6;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            HashMap<Integer, Integer> freq = new HashMap<>();

            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                freq.put(x, freq.getOrDefault(x, 0) + 1);
            }

  \
            int minFreq = Integer.MAX_VALUE;

            for (int f : freq.values()) {
                minFreq = Math.min(minFreq, f);
            }

        
            int ans = Integer.MIN_VALUE;

            for (int key : freq.keySet()) {
                if (freq.get(key) == minFreq) {
                    ans = Math.max(ans, key);
                }
            }

            System.out.println(ans);
        }

        sc.close();
    }
}