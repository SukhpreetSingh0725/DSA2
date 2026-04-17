package FA3;

import java.util.*;

class score {

    public static void validateScore(String name, String scoreStr) {
        try {
            int score;
            if (!scoreStr.matches("[0-9]+")) {
                throw new Exception("d");
            }

            score = Integer.parseInt(scoreStr);
            if (score < 0 || score > 100) {
                throw new Exception("s");
            }
            System.out.println("Correct");

        } catch (Exception e) {

            if (e.getMessage().equals("d")) {
                System.out.println("Score cannot be other than digits!");
            } else if (e.getMessage().equals("s")) {
                System.out.println("Score range invalid!");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine(); 

        for (int i = 0; i < n; i++) {
            String name = sc.nextLine();
            String score = sc.nextLine();

            validateScore(name, score);
        }

        sc.close();
    }
}
