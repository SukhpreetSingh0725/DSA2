package FA15;

import java.util.*;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

class Solution {

    // Function to print all nodes at given level
    static void printGivenLevel(Node root, int L) {

        if (root == null) {
            System.out.println(-1);
            return;
        }

        Queue<Node> q = new LinkedList<>();
        q.offer(root);

        int level = 0;

        while (!q.isEmpty()) {

            int size = q.size();

            // Required level found
            if (level == L) {

                while (!q.isEmpty()) {
                    System.out.print(q.poll().data + " ");
                }

                return;
            }

            // Process current level
            for (int i = 0; i < size; i++) {

                Node curr = q.poll();

                if (curr.left != null)
                    q.offer(curr.left);

                if (curr.right != null)
                    q.offer(curr.right);
            }

            level++;
        }

        // Level does not exist
        System.out.println(-1);
    }
}