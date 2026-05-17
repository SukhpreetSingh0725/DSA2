package FA15;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Solution {

    // Function to rotate linked list left by k nodes
    public static Node rotateList(Node head, int k) {

        // Empty list or single node
        if (head == null || head.next == null || k == 0)
            return head;

        // Find length and last node
        int len = 1;
        Node tail = head;

        while (tail.next != null) {
            tail = tail.next;
            len++;
        }

        // If k > size, leave unchanged
        if (k > len)
            return head;

        // If k == size
        if (k == len)
            return head;

        // Find kth node
        Node curr = head;

        for (int i = 1; i < k; i++) {
            curr = curr.next;
        }

        // New head
        Node newHead = curr.next;

        // Break list
        curr.next = null;

        // Attach old head at end
        tail.next = head;

        return newHead;
    }
}