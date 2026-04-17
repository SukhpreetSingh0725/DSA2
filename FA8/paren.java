package FA8;
import java.util.*;
public class paren {
    public static String checkBalanced(String s) {
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            }

            else if (ch == ')' || ch == '}' || ch == ']') {

                if (st.isEmpty()) return "Error";

                char top = st.pop();

                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
                    return "Error";
                }
            }
        }

        return st.isEmpty() ? "Success" : "Error";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        sc.nextLine();

        while (t-- > 0) {
            String s = sc.nextLine();
            System.out.println(checkBalanced(s));
        }

        sc.close();
    }
}