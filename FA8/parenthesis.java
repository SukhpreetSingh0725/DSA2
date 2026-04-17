package FA8;

import java.util.*;

public class parenthesis {

    public static int balancedString(String s) {
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(' || ch == '{') {
                st.push(i);
            }
            else if (ch == ')' || ch == '}') {

                if (st.isEmpty()) {
                    return i; 
                }

                char open = s.charAt(st.peek());
                if ((ch == ')' && open == '(') ||
                    (ch == '}' && open == '{')) {
                    st.pop();
                } else {
                    return i;
                }
            }
        }

       
        if (!st.isEmpty()) {
            return s.length();
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        System.out.println(balancedString(s));

        sc.close();
    }
}