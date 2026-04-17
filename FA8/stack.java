package FA8;

import java.util.*;

public class stack {

    static Stack<Integer> st = new Stack<>();
    static Stack<Integer> minSt = new Stack<>();

    public static void push(int x) {
        st.push(x);

        if (minSt.isEmpty() || x <= minSt.peek()) {
            minSt.push(x);
        }
    }

    public static int pop() {
        if (st.isEmpty()) return -1;

        int val = st.pop();

        if (!minSt.isEmpty() && val == minSt.peek()) {
            minSt.pop();
        }

        return val;
    }

    public static int getMin() {
        if (minSt.isEmpty()) return -1;
        return minSt.peek();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int q = sc.nextInt();

            StringBuilder ans = new StringBuilder();

            while (q-- > 0) {
                int type = sc.nextInt();

                if (type == 1) {
                    int x = sc.nextInt();
                    push(x);
                } 
                else if (type == 2) {
                    ans.append(pop()).append(" ");
                } 
                else if (type == 3) {
                    ans.append(getMin()).append(" ");
                }
            }

            System.out.println(ans.toString().trim());
        }

        sc.close();
    }
}