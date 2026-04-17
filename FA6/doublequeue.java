package FA6;

import java.util.*;

public class doublequeue {

    public static void doubleQueue(Queue<Integer> q) {
        int n = q.size();

        for (int i = 0; i < n; i++) {
            int val = q.poll(); 

            q.offer(val);      
            q.offer(val);      
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            q.offer(sc.nextInt());
        }

        doubleQueue(q);

        // print queue
        while (!q.isEmpty()) {
            System.out.print(q.poll() + " ");
        }

        sc.close();
    }
}
