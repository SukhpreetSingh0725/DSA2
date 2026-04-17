package FA2;

import java.util.*;

public class safedivison {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            int x = sc.nextInt();
            int y = sc.nextInt();

            int result = x / y;
            System.out.println(result);

        } catch (InputMismatchException e) {
            // print only class name
            System.out.println(e.getClass().getName());

        } catch (ArithmeticException e) {
            // print full exception (with message)
            System.out.println(e);
        }

        sc.close();
    }
}
