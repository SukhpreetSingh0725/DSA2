package FA6;

import java.util.*;

public class longdistinct {

    public static int longestKDistinct(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0, maxLen = -1;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            map.put(ch, map.getOrDefault(ch, 0) + 1);

            // shrink window if > k unique chars
            while (map.size() > k) {
                char leftChar = s.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);

                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }
                left++;
            }

            // check exactly k unique chars
            if (map.size() == k) {
                maxLen = Math.max(maxLen, right - left + 1);
            }
        }

        return maxLen;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            String str = sc.next();
            int k = sc.nextInt();

            System.out.println(longestKDistinct(str, k));
        }

        sc.close();
    }
}
