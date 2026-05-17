package FA12;

import java.util.*;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class StackUsingLinkedList {

    Node top;

    // Push operation
    void push(int data) {

        Node newNode = new Node(data);

        newNode.next = top;
        top = newNode;
    }

    // Pop operation
    int pop() {

        // Stack empty
        if (top == null) {
            return -1;
        }

        int val = top.data;
        top = top.next;

        return val;
    }
}

public class undo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {

            int Q = sc.nextInt();

            StackUsingLinkedList st = new StackUsingLinkedList();

            for (int i = 0; i < Q; i++) {

                int type = sc.nextInt();

                // Push
                if (type == 1) {

                    int item = sc.nextInt();
                    st.push(item);
                }

                // Pop
                else if (type == 2) {

                    System.out.print(st.pop() + " ");
                }
            }

            System.out.println();
        }
    }
}