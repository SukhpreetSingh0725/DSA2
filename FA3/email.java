package FA3;

import java.util.*;

public class email {

    public static void isvalidemail(String id) {
        try {
            int atCount = 0;
            int dotCount = 0;

            for (char c : id.toCharArray()) {
                if (c == '@') atCount++;
                if (c == '.') dotCount++;
            }

            if (atCount != 1) {
                throw new Exception();
            }
            if (dotCount != 1) {
                throw new Exception();
            }
            int atIndex = id.indexOf('@');
            int dotIndex = id.indexOf('.');

            if (dotIndex <= atIndex + 1) {
                throw new Exception();
            }
            System.out.println("Valid");

        } catch (Exception e) {
            System.out.println("Invalid");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String email = sc.nextLine();

        isvalidemail(email);

        sc.close();
    }
}
