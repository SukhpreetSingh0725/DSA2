import java.util.*;

public class n_bits {

    public static void generate(int n, int pos, String str, int fixed) {
        if (pos == n) {
            if (str.charAt(fixed) == '1') {
                System.out.println(str);
            }
            return;
        }

        generate(n, pos + 1, str + "0", fixed);
        generate(n, pos + 1, str + "1", fixed);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int pos = sc.nextInt();

        generate(n, 0, "", pos);
    }
}