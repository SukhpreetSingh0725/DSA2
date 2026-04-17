package FA8;

import java.util.*;

public class circularq {

    static int size = 100000;
    static int[] q = new int[size];
    static int front = -1, rear = -1;

    public static int enqueue(int x) {
        if ((rear + 1) % size == front) {
            return -2;
        }
        if (front == -1) {
            front = rear = 0;
        } else {
            rear = (rear + 1) % size;
        }

        q[rear] = x;
        return 0;
    }

    public static int dequeue() {
        if (front == -1) return -1;
        int val = q[front];
        if (front == rear) {
            front = rear = -1;
        } else {
            front = (front + 1) % size;
        }
        return val;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            front = rear = -1;
            int qn = sc.nextInt();

            StringBuilder ans = new StringBuilder();

            while (qn-- > 0) {
                int type = sc.nextInt();

                if (type == 1) {
                    int x = sc.nextInt();
                    int res = enqueue(x);
                    if (res == -2) {
                        ans.append("-2 ");
                    }
                } 
                else if (type == 2) {
                    ans.append(dequeue()).append(" ");
                }
            }

            System.out.println(ans.toString().trim());
        }

        sc.close();
    }
}
