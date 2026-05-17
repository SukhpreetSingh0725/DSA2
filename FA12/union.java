package FA12;

import java.util.*;

// Node class
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Solution {

    public static Node findUnion(Node head1, Node head2) {

        // TreeSet stores unique elements in sorted order
        TreeSet<Integer> set = new TreeSet<>();

        Node temp = head1;

        // Add first list elements
        while (temp != null) {
            set.add(temp.data);
            temp = temp.next;
        }

        temp = head2;

        // Add second list elements
        while (temp != null) {
            set.add(temp.data);
            temp = temp.next;
        }

        // Create result linked list
        Node dummy = new Node(0);
        Node curr = dummy;

        for (int val : set) {
            curr.next = new Node(val);
            curr = curr.next;
        }

        return dummy.next;
    }
}