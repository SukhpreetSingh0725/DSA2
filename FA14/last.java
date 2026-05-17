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

    // Function to find nth node from end
    public static Node findNLast(Node head, int n) {

        // Empty list
        if (head == null)
            return null;

        Node fast = head;
        Node slow = head;

        // Move fast pointer n steps ahead
        for (int i = 0; i < n; i++) {

            // If n > size of list
            if (fast == null) {

                // Return last node
                Node temp = head;

                while (temp.next != null) {
                    temp = temp.next;
                }

                return temp;
            }

            fast = fast.next;
        }

        // Move both pointers
        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }

        return slow;
    }
}