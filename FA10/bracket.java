package FA10;
import java.util.*;

public class bracket {

    public static int minimumReversals(String str) {
        int n = str.length();
        if (n % 2 != 0)
            return -1;

        Stack<Character> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);
            if (ch == '[') {
                st.push(ch);
            } else {
                if (!st.isEmpty() && st.peek() == '[') {
                    st.pop();
                } else {
                    st.push(ch);
                }
            }
        }
        int open = 0, close = 0;
        while (!st.isEmpty()) {

            if (st.pop() == '[')
                open++;
            else
                close++;
        }
        return (open + 1) / 2 + (close + 1) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            String str = sc.next();
            System.out.println(minimumReversals(str));
        }
    }
}