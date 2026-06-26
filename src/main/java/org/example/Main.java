package org.example;

import java.util.*;

class Student {
    private int rollNo;
    private String name;
    private int age;
    private String dept;

    public Student(int rollNo, String name,String dept, int age) {
        this.rollNo = rollNo;
        this.name = name;
        this.dept = dept;
        this.age = age;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public String getDept() {
        return dept;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Roll No: " + rollNo +
                ", Name: " + name +
                ", Age: " + age +
                ", Department: " + dept;
    }
}

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("/n          STUDENT DATABASE            \n" );
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit\n");

            System.out.println("Enter your choice: \n");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Thank You");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addStudent() {
        System.out.print("Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Department: ");
        String dept = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();

        students.add(new Student(roll, name, dept, age));
        System.out.println("Student Added Successfully!");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No Records Found.");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    static void searchStudent() {
        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        for (Student s : students) {
            if (s.getRollNo() == roll) {
                System.out.println(s);
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    static void updateStudent() {
        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        for (Student s : students) {
            if (s.getRollNo() == roll) {

                sc.nextLine();
                System.out.print("New Name: ");
                s.setName(sc.nextLine());

                System.out.print("New Department: ");
                s.setDept(sc.nextLine());

                System.out.print("New Age: ");
                s.setAge(sc.nextInt());

                System.out.println("Updated Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    static void deleteStudent() {
        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        Iterator<Student> itr = students.iterator();

        while (itr.hasNext()) {
            Student s = itr.next();

            if (s.getRollNo() == roll) {
                itr.remove();
                System.out.println("Deleted Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }
}