package FA4;

import java.util.*;

class SecurityGate {
    private int totalVisitors;
    private int totalCash;

    public SecurityGate() {
        totalVisitors = 0;
        totalCash = 0;
    }

    public void payingVisitor() {
        totalVisitors++;
        totalCash += 50;
    }

    public void nopayVisitor() {
        totalVisitors++;
    }

    public void display() {
        System.out.println("Total Cash : " + totalCash + "/");
        System.out.println("Total Visitors : " + totalVisitors);
    }

    public void start() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            char ch = sc.next().charAt(0);

            if (ch == 'n') {
                payingVisitor();
            } else if (ch == 'v') {
                nopayVisitor();
            } else if (ch == 'q') {
                display();
                break;
            }
        }
    }
}

public class security {
    public static void main(String[] args) {
        SecurityGate gate = new SecurityGate();
        gate.start();
    }
}