package FA8;

import java.util.*;

public class queuel{
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node front = null, rear = null;
    public static void enqueue(int x) {
        Node newNode = new Node(x);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    public static int dequeue() {
        if (front == null) return -1;

        int val = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return val;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int q = sc.nextInt();
        StringBuilder ans = new StringBuilder();

        while (q-- > 0) {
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
