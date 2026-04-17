package FA8;

import java.util.*;

public class queue {

    static Stack<Integer> s1 = new Stack<>();
    static Stack<Integer> s2 = new Stack<>();

    public static void enqueue(int x) {
        s1.push(x);
    }

    public static int dequeue() {
        if (s1.isEmpty() && s2.isEmpty()) {
            return -1;
        }

        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        return s2.pop();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int q = sc.nextInt();
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < q; i++) {
            int type = sc.nextInt();

            if (type == 1) {
                int x = sc.nextInt();
                enqueue(x);
            } 
            else if (type == 2) {
                ans.append(dequeue()).append(" ");
            }
        }

        System.out.println(ans.toString().trim());
        sc.close();
    }
}