package FA6;

import java.util.*;

public class map {

    // Function to check duplicate mappings
    public static boolean hasDuplicateMappings(Map<String, String> map) {

        if (map.size() <= 1) return false;

        HashSet<String> set = new HashSet<>();

        for (String value : map.values()) {
            if (set.contains(value)) {
                return true;
            }
            set.add(value);
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            Map<String, String> map = new HashMap<>();

            for (int i = 0; i < n; i++) {
                String key = sc.next();
                String value = sc.next();
                map.put(key, value);
            }

            System.out.println(hasDuplicateMappings(map));
        }

        sc.close();
    }
}
