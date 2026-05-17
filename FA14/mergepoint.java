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

    // Function to find merge point
    public static Node findMergePoint(Node head1, Node head2) {

        Node a = head1;
        Node b = head2;

        // Traverse until both pointers become equal
        while (a != b) {

            // If a becomes null, move to head2
            if (a == null)
                a = head2;
            else
                a = a.next;

            // If b becomes null, move to head1
            if (b == null)
                b = head1;
            else
                b = b.next;
        }

        // Merge node or null
        return a;
    }
}