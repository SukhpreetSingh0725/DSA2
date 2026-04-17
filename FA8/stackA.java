package FA8;

import java.util.*;

public class stackA {

    static int MAX = 100000;
    static int[] arr = new int[MAX];
    static int top = -1;

    // push
    public static void push(int x) {
        arr[++top] = x;
    }

    // pop
    public static int pop() {
        if (top == -1) return -1;
        return arr[top--];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt(); // test cases

        while (t-- > 0) {
            top = -1; // reset stack

            int q = sc.nextInt();
            StringBuilder ans = new StringBuilder();

            while (q-- > 0) {
                int type = sc.nextInt();

                if (type == 1) {
                    int x = sc.nextInt();
                    push(x);
                } 
                else if (type == 2) {
                    ans.append(pop()).append(" ");
                }
            }

            System.out.println(ans.toString().trim());
        }

        sc.close();
    }
}
