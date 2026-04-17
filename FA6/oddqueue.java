package FA6;

import java.util.*;

public class oddqueue{

    public static void flipHalfQueue(Queue<Integer> q) {
        Stack<Integer> st = new Stack<>();
        int n = q.size();

        // Step 1: push odd index elements into stack
        for (int i = 0; i < n; i++) {
            int val = q.poll();

            if (i % 2 == 1) {
                st.push(val);
            }

            q.offer(val);
        }

        // Step 2: rebuild queue with reversed odd elements
        for (int i = 0; i < n; i++) {
            int val = q.poll();

            if (i % 2 == 1) {
                q.offer(st.pop());  // replace with reversed
            } else {
                q.offer(val);       // keep same
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            q.offer(sc.nextInt());
        }

        flipHalfQueue(q);

        // print result
        while (!q.isEmpty()) {
            System.out.print(q.poll() + " ");
        }

        sc.close();
    }
}