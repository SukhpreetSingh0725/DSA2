package FA4;

import java.util.*;

class Circle {
    private double radius;
    private static final double PI = 3.1415;

    // Default constructor
    public Circle() {
        this.radius = 2.0;
    }

    // Parameterized constructor
    public Circle(double r) {
        this.radius = r;
    }

    // Get Area
    public double getArea() {
        return PI * radius * radius;
    }

    // Get Circumference
    public double getCircum() {
        return 2 * PI * radius;
    }

    // Get Radius
    public double getRadius() {
        return radius;
    }

    // Set Radius
    public void setRadius(double r) {
        this.radius = r;
    }
}

public class circle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        if (t == 2) {
            double r = sc.nextDouble();
            Circle c = new Circle(r);

            System.out.printf("%.2f\n", c.getArea());
            System.out.printf("%.2f\n", c.getCircum());
            System.out.printf("%.2f\n", c.getRadius());

        } else {
            Circle c = new Circle();

            // initial values
            System.out.printf("%.2f\n", c.getArea());
            System.out.printf("%.2f\n", c.getCircum());
            System.out.printf("%.2f\n", c.getRadius());

            double r = sc.nextDouble();
            c.setRadius(r);

            // updated values
            System.out.printf("%.2f\n", c.getArea());
            System.out.printf("%.2f\n", c.getCircum());
            System.out.printf("%.2f\n", c.getRadius());
        }

        sc.close();
    }
}
