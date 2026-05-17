package FA14;

class Solution {

    public static Node revAltKNodes(Node head, int k) {

        if (head == null || k <= 1)
            return head;

        // Count nodes
        int n = 0;
        Node temp = head;

        while (temp != null) {
            n++;
            temp = temp.next;
        }

        // Store data in array
        int[] arr = new int[n];

        temp = head;
        int idx = 0;

        while (temp != null) {
            arr[idx++] = temp.data;
            temp = temp.next;
        }

        // Reverse every alternate K block
        for (int i = 0; i < n; i += 2 * k) {

            int l = i;
            int r = Math.min(i + k - 1, n - 1);

            while (l < r) {

                int t = arr[l];
                arr[l] = arr[r];
                arr[r] = t;

                l++;
                r--;
            }
        }

        // Copy back to linked list
        temp = head;
        idx = 0;

        while (temp != null) {
            temp.data = arr[idx++];
            temp = temp.next;
        }

        return head;
    }
}