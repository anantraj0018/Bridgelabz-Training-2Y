
import java.util.Scanner;

class SinglyLinkedListStudentRecord {

    int roll;
    String name;
    int age;
    String grade;

    Student next;

    Student(int roll, String name, int age, String grade) {
        this.roll = roll;
        this.name = name;
        this.age = age;
        this.grade = grade;
        next = null;
    }
}

public class Main {

    static Student head = null;
    static Scanner sc = new Scanner(System.in);

    static void addBeginning() {

        System.out.print("Enter Roll Number: ");
        int r = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Name: ");
        String n = sc.nextLine();

        System.out.print("Enter Age: ");
        int a = sc.nextInt();

        System.out.print("Enter Grade: ");
        String g = sc.next();

        Student newNode = new Student(r, n, a, g);

        newNode.next = head;
        head = newNode;

        System.out.println("Student Added Successfully!");
    }

    static void addEnd() {

        System.out.print("Enter Roll Number: ");
        int r = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Name: ");
        String n = sc.nextLine();

        System.out.print("Enter Age: ");
        int a = sc.nextInt();

        System.out.print("Enter Grade: ");
        String g = sc.next();

        Student newNode = new Student(r, n, a, g);

        if (head == null) {
            head = newNode;
        } else {
            Student temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        System.out.println("Student Added Successfully!");
    }

    static void addPosition() {

        System.out.print("Enter Position: ");
        int pos = sc.nextInt();

        if (pos < 1) {
            System.out.println("Invalid Position!");
            return;
        }

        if (pos == 1) {
            addBeginning();
            return;
        }

        Student temp = head;

        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid Position!");
            return;
        }

        System.out.print("Enter Roll Number: ");
        int r = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Name: ");
        String n = sc.nextLine();

        System.out.print("Enter Age: ");
        int a = sc.nextInt();

        System.out.print("Enter Grade: ");
        String g = sc.next();

        Student newNode = new Student(r, n, a, g);

        newNode.next = temp.next;
        temp.next = newNode;

        System.out.println("Student Added Successfully!");
    }

    static void deleteStudent() {

        System.out.print("Enter Roll Number: ");
        int r = sc.nextInt();

        if (head == null) {
            System.out.println("List is Empty!");
            return;
        }

        if (head.roll == r) {
            head = head.next;
            System.out.println("Student Deleted!");
            return;
        }

        Student temp = head;

        while (temp.next != null && temp.next.roll != r) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Student Not Found!");
        } else {
            temp.next = temp.next.next;
            System.out.println("Student Deleted!");
        }
    }

    static void searchStudent() {

        System.out.print("Enter Roll Number: ");
        int r = sc.nextInt();

        Student temp = head;

        while (temp != null) {

            if (temp.roll == r) {
                System.out.println("Student Found!");
                System.out.println("Roll: " + temp.roll);
                System.out.println("Name: " + temp.name);
                System.out.println("Age: " + temp.age);
                System.out.println("Grade: " + temp.grade);
                return;
            }

            temp = temp.next;
        }

        System.out.println("Student Not Found!");
    }

    static void display() {

        if (head == null) {
            System.out.println("List is Empty!");
            return;
        }

        Student temp = head;

        while (temp != null) {

            System.out.println("\nRoll Number: " + temp.roll);
            System.out.println("Name: " + temp.name);
            System.out.println("Age: " + temp.age);
            System.out.println("Grade: " + temp.grade);

            temp = temp.next;
        }
    }

    static void updateGrade() {

        System.out.print("Enter Roll Number: ");
        int r = sc.nextInt();

        Student temp = head;

        while (temp != null) {

            if (temp.roll == r) {

                System.out.print("Enter New Grade: ");
                temp.grade = sc.next();

                System.out.println("Grade Updated!");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Student Not Found!");
    }

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n--- Student Record Management ---");
            System.out.println("1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Specific Position");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. Display Students");
            System.out.println("7. Update Grade");
            System.out.println("8. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addBeginning();
                    break;

                case 2:
                    addEnd();
                    break;

                case 3:
                    addPosition();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    searchStudent();
                    break;

                case 6:
                    display();
                    break;

                case 7:
                    updateGrade();
                    break;

                case 8:
                    System.out.println("Program Exited!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);
    }
}
