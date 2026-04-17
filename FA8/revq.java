package FA8;

import java.util.*;

public class revq {

    public static void reverseQueue(Queue<Integer> q) {
        Stack<Integer> st = new Stack<>();

        while (!q.isEmpty()) {
            st.push(q.poll());
        }
        while (!st.isEmpty()) {
            q.add(st.pop());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            Queue<Integer> q = new LinkedList<>();

            for (int i = 0; i < n; i++) {
                q.add(sc.nextInt());
            }

            reverseQueue(q);

            while (!q.isEmpty()) {
                System.out.print(q.poll() + " ");
            }
            System.out.println();
        }
    }
}
