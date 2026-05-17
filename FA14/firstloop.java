package FA14;

class Node {
    String data;
    Node next;

    Node(String data) {
        this.data = data;
        this.next = null;
    }
}

class Solution {

    // Function to find special employee
    public static Node specialEmployee(Node head) {

        // Empty list
        if (head == null)
            return null;

        Node slow = head;
        Node fast = head;

        // Detect loop using Floyd Cycle Detection
        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            // Loop found
            if (slow == fast) {

                slow = head;

                // Find starting node of loop
                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                }

                return slow;
            }
        }

        // No special employee
        return null;
    }
}