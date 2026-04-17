package FA2;
import java.util.*;
class Person {
    String name;
    String color;
    int number_of_eyes;
    int debut_year;

    public Person(String name, String color, int number_of_eyes, int debut_year) {
        this.name = name;
        this.color = color;
        this.number_of_eyes = number_of_eyes;
        this.debut_year = debut_year;
    }
}

class Actor extends Person {

    public Actor(String name, String color, int number_of_eyes, int debut_year) {
        super(name, color, number_of_eyes, debut_year);
    }

    public String toString() {
        return "The person " + name + " is an Actor. He is " + color +
               " in color, has " + number_of_eyes +
               " eyes and debut in " + debut_year;
    }
}

class Actress extends Person {

    public Actress(String name, String color, int number_of_eyes, int debut_year) {
        super(name, color, number_of_eyes, debut_year);
    }

    public String toString() {
        return "The person " + name + " is an Actress. She is " + color +
               " in color, has " + number_of_eyes +
               " eyes and debut in " + debut_year;
    }
}

public class Actor_Actress {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name1 = sc.nextLine();
        String color1 = sc.nextLine();
        int eyes1 = sc.nextInt();
        int debut1 = sc.nextInt();
        sc.nextLine();

        String name2 = sc.nextLine();
        String color2 = sc.nextLine();
        int eyes2 = sc.nextInt();
        int debut2 = sc.nextInt();

        Actor actor = new Actor(name1, color1, eyes1, debut1);
        Actress actress = new Actress(name2, color2, eyes2, debut2);

        System.out.println(actor.toString());
        System.out.println(actress.toString());

        sc.close();
    }
}