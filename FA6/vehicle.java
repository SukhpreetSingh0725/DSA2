package FA6;

import java.util.*;

// Interface
interface Vehicle {
    void changeGear(int gear);
    void speedUp(int increment);
    void applyBrakes(int decrement);
}

// Car class
class Car implements Vehicle {
    int gear;
    int speed;

    public void changeGear(int gear) {
        this.gear = gear;
    }

    public void speedUp(int increment) {
        speed += increment;
    }

    public void applyBrakes(int decrement) {
        speed -= decrement;
    }

    public String toString() {
        return speed + "kmph";
    }
}

// Bike class
class Bike implements Vehicle {
    int gear;
    int speed;

    public void changeGear(int gear) {
        this.gear = gear;
    }

    public void speedUp(int increment) {
        speed += increment;
    }

    public void applyBrakes(int decrement) {
        speed -= decrement;
    }

    public String toString() {
        return speed + "kmph";
    }
}


public class vehicle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        sc.nextLine();

        while (t-- > 0) {
            String type = sc.nextLine();

            Vehicle v;

            if (type.equals("Car")) {
                v = new Car();
            } else {
                v = new Bike();
            }

            while (true) {
                String line = sc.nextLine();

                if (line.equals("print")) {
                    System.out.println(v.toString());
                    break;
                }

                String[] parts = line.split(" ");
                String cmd = parts[0];
                int val = Integer.parseInt(parts[1]);

                if (cmd.equals("changeGear")) {
                    v.changeGear(val);
                } else if (cmd.equals("speedUp")) {
                    v.speedUp(val);
                } else if (cmd.equals("applyBrakes")) {
                    v.applyBrakes(val);
                }
            }
        }

        sc.close();
    }
}
