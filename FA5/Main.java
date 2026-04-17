package FA5;

import java.util.*;

class Person {
    protected String name;
    protected int age;
    protected char sex;

    public Person(String name, int age, char sex) {
        this.name = name;
        this.age = age;
        this.sex = sex;
    }

    public void show_person_data() {
        System.out.println("Name:" + name);
        System.out.println("Age:" + age);
        System.out.println("Sex:" + sex);
    }
}


class Student extends Person {
    protected int rollno;
    protected String course;

    public Student(String name, int age, char sex, int rollno, String course) {
        super(name, age, sex);
        this.rollno = rollno;
        this.course = course;
    }

    public void show_s_data() {
        show_person_data();
        System.out.println("Rollno:" + rollno);
        System.out.println("Course:" + course);
    }
}


class Faculty extends Person {
    protected String designation;
    protected String department;

    public Faculty(String name, int age, char sex, String designation, String department) {
        super(name, age, sex);
        this.designation = designation;
        this.department = department;
    }

    public void show_faculty_data() {
        show_person_data();
        System.out.println("Designation:" + designation);
        System.out.println("Department:" + department);
    }
}


class Publications extends Faculty {
    private int number_of_research_papers;
    private int number_of_books;

    public Publications(String name, int age, char sex,
                        String designation, String department,
                        int papers, int books) {
        super(name, age, sex, designation, department);
        this.number_of_research_papers = papers;
        this.number_of_books = books;
    }

    public void show_pub_data() {
        show_person_data();
        System.out.println("Designation:" + designation);
        System.out.println("Department:" + department);
        System.out.println("Research papers:" + number_of_research_papers);
        System.out.println("Books:" + number_of_books);
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            String name = sc.nextLine();
            int age = sc.nextInt();
            char sex = sc.next().charAt(0);
            int rollno = sc.nextInt();
            sc.nextLine();
            String course = sc.nextLine();

            Student s = new Student(name, age, sex, rollno, course);
            s.show_s_data();

        } else if (choice == 2) {
            String name = sc.nextLine();
            int age = sc.nextInt();
            char sex = sc.next().charAt(0);
            sc.nextLine();
            String designation = sc.nextLine();
            String department = sc.nextLine();
            int papers = sc.nextInt();
            int books = sc.nextInt();

            Publications p = new Publications(name, age, sex, designation, department, papers, books);
            p.show_pub_data();
        }

        sc.close();
    }
}
