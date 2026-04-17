package FA6;

import java.util.*;

// Interface 1
interface GeometricObject {
    double getPerimeter();
    double getArea();
}

// Interface 2
interface Resizable {
    void resize(int percent);
}

// Rectangle class
class Rectangle implements GeometricObject {
    protected double length;
    protected double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double getPerimeter() {
        return 2 * (length + width);
    }

    public double getArea() {
        return length * width;
    }

    public String toString() {
        return String.format("Rectangle[length=%.1f, width=%.1f]", length, width);
    }
}

// ResizableRectangle class
class ResizableRectangle extends Rectangle implements Resizable {

    public ResizableRectangle(double length, double width) {
        super(length, width);
    }

    public void resize(int percent) {
        length = length * percent / 100.0;
        width = width * percent / 100.0;
    }
}

// Main class
public class rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double length = sc.nextDouble();
        double width = sc.nextDouble();
        int percent = sc.nextInt();

        ResizableRectangle rect = new ResizableRectangle(length, width);

        // Original
        System.out.println(rect);
        System.out.printf("%.2f\n", rect.getPerimeter());
        System.out.printf("%.2f\n", rect.getArea());

        // Resize
        rect.resize(percent);

        // After resize
        System.out.println(rect);
        System.out.printf("%.2f\n", rect.getPerimeter());
        System.out.printf("%.2f\n", rect.getArea());

        sc.close();
    }
}
