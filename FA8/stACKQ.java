package FA8;

import java.util.*;

public class stACKQ {

    static Queue<Integer> q1 = new LinkedList<>();
    static Queue<Integer> q2 = new LinkedList<>();

    public static void push(int x) {
        // step 1: push into q2
        q2.add(x);

        // step 2: move all from q1 to q2
        while (!q1.isEmpty()) {
            q2.add(q1.poll());
        }

        // step 3: swap q1 and q2
        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }

    public static int pop() {
        if (q1.isEmpty()) return -1;
        return q1.poll();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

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
        }

        System.out.println(ans.toString().trim());
        sc.close();
    }
}
