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

    public static Node findIntersection(Node head1, Node head2) {

        // Store elements of first list
        HashSet<Integer> set1 = new HashSet<>();

        Node temp = head1;

        while (temp != null) {
            set1.add(temp.data);
            temp = temp.next;
        }

        // Store common elements in TreeSet (sorted + unique)
        TreeSet<Integer> resultSet = new TreeSet<>();

        temp = head2;

        while (temp != null) {

            if (set1.contains(temp.data)) {
                resultSet.add(temp.data);
            }

            temp = temp.next;
        }

        // Create result linked list
        Node dummy = new Node(0);
        Node curr = dummy;

        for (int val : resultSet) {
            curr.next = new Node(val);
            curr = curr.next;
        }

        return dummy.next;
    }
}