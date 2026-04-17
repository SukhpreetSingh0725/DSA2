import java.util.*;
public class Main {
    public static int decimalToBinary(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return decimalToBinary(n / 2) * 10 + (n % 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt(); 

        while (t-- > 0) {
            int num = sc.nextInt();
            int result = decimalToBinary(num);
            System.out.println(result);
        }

        sc.close();
    }
}