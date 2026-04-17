package FA3;

import java.util.*;

class Number {
    protected int n;
    public Number(int num) {
        this.n = num;
    }
}


class Square extends Number {

    public Square(int num) {
        super(num);
    }

    public void cal() {
        System.out.println(n * n);
    }
}
class Cube extends Number {

    public Cube(int num) {
        super(num);
    }

    public void cal() {
        System.out.println(n * n * n);
    }
}

public class cube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Square sq = new Square(n);
        Cube cb = new Cube(n);
        sq.cal();  
        cb.cal();
        sc.close();
    }
}