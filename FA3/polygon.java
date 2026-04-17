import java.util.*;

class Polygon {
    protected int sides;

    public Polygon(int s) {
        this.sides = s;
    }

  
    public void draw() {
        if (sides == 4) {
            System.out.println("Square has 4 sides");
        } else if (sides == 3) {
            System.out.println("Triangle has 3 sides");
        } else {
            System.out.println("Polygon of " + sides + " sides");
        }
    }
}
class Square extends Polygon {
    public Square() {
        super(4);
    }
}


class Triangle extends Polygon {
    public Triangle() {
        super(3);
    }
}

public class polygon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int s = sc.nextInt();

        Square sq = new Square();
        Triangle tr = new Triangle();
        Polygon poly = new Polygon(s);

        // Output
        sq.draw();
        tr.draw();
        poly.draw();

        sc.close();
    }
}