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

    // Function to print maximum at each level
    static void printLevelWiseMax(Node root) {

        if (root == null)
            return;

        Queue<Node> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {

            int size = q.size();
            int max = Integer.MIN_VALUE;

            for (int i = 0; i < size; i++) {

                Node curr = q.poll();

                max = Math.max(max, curr.data);

                if (curr.left != null)
                    q.offer(curr.left);

                if (curr.right != null)
                    q.offer(curr.right);
            }

            System.out.println(max);
        }
    }
}