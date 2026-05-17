package FA15;

class Node {
    int data;
    Node next, prev;

    Node(int data) {
        this.data = data;
        next = prev = null;
    }
}

class Solution {

    // Function to rotate doubly linked list by k nodes
    public static Node rotateByK(Node head, int k) {

        // Empty list or single node
        if (head == null || head.next == null || k == 0)
            return head;

        // Find length and tail
        int n = 1;
        Node tail = head;

        while (tail.next != null) {
            tail = tail.next;
            n++;
        }

        // Handle k > n
        k = k % n;

        // No rotation needed
        if (k == 0)
            return head;

        // Find new tail
        int steps = n - k;

        Node newTail = head;

        for (int i = 1; i < steps; i++) {
            newTail = newTail.next;
        }

        // New head
        Node newHead = newTail.next;

        // Break the list
        newTail.next = null;
        newHead.prev = null;

        // Connect old tail to old head
        tail.next = head;
        head.prev = tail;

        return newHead;
    }
}
