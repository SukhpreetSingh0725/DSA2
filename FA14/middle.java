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

    // Function to find middle node
    public static Node findMiddle(Node head) {

        // Empty list
        if (head == null)
            return null;

        Node slow = head;
        Node fast = head;

        // Move slow by 1 step and fast by 2 steps
        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;
        }

        // slow points to middle node
        return slow;
    }
}