package FA2;
import java.util.*;

class Countnumber {

    public static int countNumber(int[] arr, int n) {
        int count = 0;

      
        int totalSum = 0;
        for (int i = 0; i < n; i++) {
            totalSum += arr[i];
        }

        try {
            for (int i = 0; i < n; i++) {

                int Si = totalSum - arr[i]; // sum except current

                // check divisor condition
                if (Si % arr[i] == 0) {
                    count++;
                }
            }

        } catch (ArithmeticException e) {
     
            System.out.println(e);
            return -1; 
        }

        return count;
    }
}

public class arrayexception {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = Countnumber.countNumber(arr, n);

        if (result != -1) {
            System.out.println(result);
        }

        sc.close();
    }
}
