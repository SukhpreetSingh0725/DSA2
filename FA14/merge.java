package FA14;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Solution {

    // Function to merge two sorted linked lists
    public static Node mergeLists(Node head1, Node head2) {

        // If one list is empty
        if (head1 == null)
            return head2;

        if (head2 == null)
            return head1;

        Node dummy = new Node(0);
        Node tail = dummy;

        Node p1 = head1;
        Node p2 = head2;

        // Merge lists
        while (p1 != null && p2 != null) {

            if (p1.data <= p2.data) {
                tail.next = p1;
                p1 = p1.next;
            } else {
                tail.next = p2;
                p2 = p2.next;
            }

            tail = tail.next;
        }

        // Remaining nodes
        if (p1 != null)
            tail.next = p1;

        if (p2 != null)
            tail.next = p2;

        return dummy.next;
    }
}