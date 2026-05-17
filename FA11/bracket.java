package FA11;

import java.util.*;

public class bracket {

    public static int minimumReversals(String str) {

        StringBuilder brackets = new StringBuilder();

        // Extract only curly brackets
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == '{' || ch == '}') {
                brackets.append(ch);
            }
        }

        int n = brackets.length();

        // Odd number of brackets cannot be balanced
        if (n % 2 != 0)
            return -1;

        Stack<Character> st = new Stack<>();

        // Remove balanced brackets
        for (int i = 0; i < n; i++) {

            char ch = brackets.charAt(i);

            if (ch == '{') {
                st.push(ch);
            } else {

                if (!st.isEmpty() && st.peek() == '{') {
                    st.pop();
                } else {
                    st.push(ch);
                }
            }
        }

        int open = 0, close = 0;

        // Count remaining brackets
        while (!st.isEmpty()) {

            if (st.pop() == '{')
                open++;
            else
                close++;
        }

        // Minimum reversals formula
        return (open + 1) / 2 + (close + 1) / 2;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T = Integer.parseInt(sc.nextLine());

        while (T-- > 0) {

            String str = sc.nextLine();

            System.out.println(minimumReversals(str));
        }
    }
}