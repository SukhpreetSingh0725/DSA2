import java.util.*;

// Interface
interface figure {
    double pi = 3.142;
    double area();
}

// Class implementing interface
class circle implements figure {
    private int radius;

    // setter
    public void setRadius(int r) {
        this.radius = r;
    }

    // override area method
    public double area() {
        return pi * radius * radius;
    }
}

// Main class
public class area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int r = sc.nextInt();

            circle c = new circle();
            c.setRadius(r);

            System.out.printf("%.2f\n", c.area());
        }

        sc.close();
    }
}