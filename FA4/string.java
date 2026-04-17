package FA4;

import java.util.*;

class DisplayStrings {
    public void display(String s) {
        System.out.println(s);
    }

   
    public void display(String s1, String s2) {
        System.out.println(s1 + "-" + s2);
    }
}

public class string {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine(); 

        DisplayStrings obj = new DisplayStrings();

        if (n == 1) {
            String s = sc.nextLine();
            obj.display(s);
        } else if (n == 2) {
            String s1 = sc.nextLine();
            String s2 = sc.nextLine();
            obj.display(s1, s2);
        }

        sc.close();
    }
}
