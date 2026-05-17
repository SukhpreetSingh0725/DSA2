package FA10;

import java.util.*;

public class primeQ {

    public static boolean isPrime(int n) {
        if (n < 2)
            return false;

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0)
                return false;
        }

        return true;
    }

    public static void changeQueueElements(Queue<Integer> q) {
        int n = q.size();
        ArrayList<Integer> arr = new ArrayList<>();
        while (!q.isEmpty()) {
            arr.add(q.poll());
        }

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            if (isPrime(i)) {
                st.push(arr.get(i));
            }
        }

        for (int i = 0; i < n; i++) {
            if (isPrime(i)) {
                arr.set(i, st.pop());
            }
        }
        for (int x : arr) {
            q.offer(x);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            q.offer(sc.nextInt());
        }

        changeQueueElements(q);

        while (!q.isEmpty()) {
            System.out.print(q.poll() + " ");
        }
    }
} {
    
}
