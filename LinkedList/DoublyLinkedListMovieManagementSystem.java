
import java.util.Scanner;

class DoublyLinkedListMovieManagementSystem {

    String title;
    String director;
    int year;
    double rating;

    Movie next;
    Movie prev;

    Movie(String title, String director, int year, double rating) {
        this.title = title;
        this.director = director;
        this.year = year;
        this.rating = rating;
        next = null;
        prev = null;
    }
}

public class Main {

    static Movie head = null;
    static Movie tail = null;

    static Scanner sc = new Scanner(System.in);

    static Movie createMovie() {

        sc.nextLine();

        System.out.print("Enter Movie Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Director: ");
        String director = sc.nextLine();

        System.out.print("Enter Release Year: ");
        int year = sc.nextInt();

        System.out.print("Enter Rating: ");
        double rating = sc.nextDouble();

        return new Movie(title, director, year, rating);
    }

    static void addBeginning() {

        Movie newNode = createMovie();

        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }

        System.out.println("Movie Added Successfully!");
    }

    static void addEnd() {

        Movie newNode = createMovie();

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }

        System.out.println("Movie Added Successfully!");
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

        Movie temp = head;

        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid Position!");
            return;
        }

        if (temp == tail) {
            addEnd();
            return;
        }

        Movie newNode = createMovie();

        newNode.next = temp.next;
        newNode.prev = temp;

        temp.next.prev = newNode;
        temp.next = newNode;

        System.out.println("Movie Added Successfully!");
    }

    static void removeMovie() {

        sc.nextLine();

        System.out.print("Enter Movie Title: ");
        String title = sc.nextLine();

        Movie temp = head;

        while (temp != null && !temp.title.equalsIgnoreCase(title)) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Movie Not Found!");
            return;
        }

        if (temp == head) {
            head = head.next;
        } else {
            temp.prev.next = temp.next;
        }

        if (temp == tail) {
            tail = tail.prev;
        } else {
            temp.next.prev = temp.prev;
        }

        System.out.println("Movie Removed Successfully!");
    }

    static void searchMovie() {

        sc.nextLine();

        System.out.println("1. Search by Director");
        System.out.println("2. Search by Rating");
        System.out.print("Enter Choice: ");

        int ch = sc.nextInt();
        sc.nextLine();

        Movie temp = head;
        boolean found = false;

        if (ch == 1) {

            System.out.print("Enter Director Name: ");
            String director = sc.nextLine();

            while (temp != null) {

                if (temp.director.equalsIgnoreCase(director)) {
                    displayMovie(temp);
                    found = true;
                }

                temp = temp.next;
            }

        } else if (ch == 2) {

            System.out.print("Enter Rating: ");
            double rating = sc.nextDouble();

            while (temp != null) {

                if (temp.rating == rating) {
                    displayMovie(temp);
                    found = true;
                }

                temp = temp.next;
            }

        } else {
            System.out.println("Invalid Choice!");
            return;
        }

        if (!found) {
            System.out.println("Movie Not Found!");
        }
    }

    static void displayMovie(Movie temp) {

        System.out.println("\nTitle: " + temp.title);
        System.out.println("Director: " + temp.director);
        System.out.println("Year: " + temp.year);
        System.out.println("Rating: " + temp.rating);
    }

    static void displayForward() {

        Movie temp = head;

        if (temp == null) {
            System.out.println("List is Empty!");
            return;
        }

        while (temp != null) {
            displayMovie(temp);
            temp = temp.next;
        }
    }

    static void displayReverse() {

        Movie temp = tail;

        if (temp == null) {
            System.out.println("List is Empty!");
            return;
        }

        while (temp != null) {
            displayMovie(temp);
            temp = temp.prev;
        }
    }

    static void updateRating() {

        sc.nextLine();

        System.out.print("Enter Movie Title: ");
        String title = sc.nextLine();

        Movie temp = head;

        while (temp != null) {

            if (temp.title.equalsIgnoreCase(title)) {

                System.out.print("Enter New Rating: ");
                temp.rating = sc.nextDouble();

                System.out.println("Rating Updated Successfully!");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Movie Not Found!");
    }

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n--- Movie Management System ---");
            System.out.println("1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Specific Position");
            System.out.println("4. Remove Movie");
            System.out.println("5. Search Movie");
            System.out.println("6. Display Forward");
            System.out.println("7. Display Reverse");
            System.out.println("8. Update Rating");
            System.out.println("9. Exit");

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
                    removeMovie();
                    break;

                case 5:
                    searchMovie();
                    break;

                case 6:
                    displayForward();
                    break;

                case 7:
                    displayReverse();
                    break;

                case 8:
                    updateRating();
                    break;

                case 9:
                    System.out.println("Program Exited!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 9);
    }
}
