package FA2;

import java.util.*;

public class mergeArray {

    public static int[] mergeStudents(int[] a, int[] b, int n, int m) {
        int[] res = new int[n + m];

        int i = 0, j = 0, k = 0;

        while (i < n && j < m) {
            if (a[i] >= b[j]) {
                res[k++] = a[i++];
            } else {
                res[k++] = b[j++];
            }
        }

        while (i < n) {
            res[k++] = a[i++];
        }

        while (j < m) {
            res[k++] = b[j++];
        }

        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int m = sc.nextInt();
        int[] b = new int[m];
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        int[] res = mergeStudents(a, b, n, m);

    
        for (int x : res) {
            System.out.print(x + " ");
        }
    }
}
