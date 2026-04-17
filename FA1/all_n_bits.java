import java.util.*;

public class all_n_bits {

    public static void generate(int n, String str) {
        if (str.length() == n) {
            System.out.println(str);
            return;
        }

        generate(n, str + "0");
        generate(n, str + "1");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        generate(n, "");
    }
}