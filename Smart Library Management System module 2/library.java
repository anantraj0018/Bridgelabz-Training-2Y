
import java.util.Scanner;

class Book {
    int bookId;
    String title, author;
    double price;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void display() {
        System.out.print("[" + bookId + "] " + title +
                " (Rs. " + price + ")");
    }
}

class BookNode {
    Book book;
    BookNode next;

    BookNode(Book book) {
        this.book = book;
        next = null;
    }
}

class HistoryNode {
    Book book;
    HistoryNode prev, next;

    HistoryNode(Book book) {
        this.book = book;
    }
}

class StackNode {
    Book book;
    StackNode next;

    StackNode(Book book) {
        this.book = book;
    }
}

class QueueNode {
    String name;
    QueueNode next;

    QueueNode(String name) {
        this.name = name;
        next = null;
    }
}

// Task 4: Return Stack
class ReturnStack {
    StackNode top;

    void returnBook(Book book) {
        StackNode newNode = new StackNode(book);
        newNode.next = top;
        top = newNode;
        System.out.println("Book added to return stack.");
    }

    Book processReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty!");
            return null;
        }

        Book book = top.book;
        top = top.next;

        System.out.print("Processed Return: ");
        book.display();
        System.out.println();

        return book;
    }

    void peekTopReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty!");
        } else {
            System.out.print("Top Return Book: ");
            top.book.display();
            System.out.println();
        }
    }
}

// Task 5: Reservation Queue
class ReservationQueue {
    QueueNode front, rear;

    // Enqueue
    void joinWaitlist(String name) {
        QueueNode newNode = new QueueNode(name);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        System.out.println(name + " joined the waitlist.");
    }

    // Dequeue
    String allocateBook() {
        if (front == null) {
            System.out.println("Waitlist is empty!");
            return null;
        }

        String name = front.name;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        System.out.println("Book allocated to: " + name);
        return name;
    }

    // Display Queue
    void displayWaitlist() {
        if (front == null) {
            System.out.println("Waitlist is empty!");
            return;
        }

        QueueNode temp = front;

        System.out.println("Reservation Waitlist:");
        while (temp != null) {
            System.out.print(temp.name + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}

class LibraryManagement {
    BookNode head;
    HistoryNode historyHead, historyTail;

    void addBook(Book book) {
        BookNode newNode = new BookNode(book);

        if (head == null) {
            head = newNode;
            return;
        }

        BookNode temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // Task 1
    BookNode removeDuplicates(BookNode head) {
        BookNode temp = head;

        while (temp != null && temp.next != null) {
            if (temp.book.bookId == temp.next.book.bookId) {
                temp.next = temp.next.next;
            } else {
                temp = temp.next;
            }
        }
        return head;
    }

    // Task 2
    int searchByTitleRecursive(BookNode head, String query) {
        if (head == null) return 0;

        int count = 0;

        if (head.book.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.print("Found: ");
            head.book.display();
            System.out.println();
            count = 1;
        }

        return count + searchByTitleRecursive(head.next, query);
    }

    void displayBooks() {
        BookNode temp = head;

        while (temp != null) {
            temp.book.display();
            System.out.print(" -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Task 3
    void addHistory(Book book) {
        HistoryNode newNode = new HistoryNode(book);

        if (historyHead == null) {
            historyHead = historyTail = newNode;
        } else {
            historyTail.next = newNode;
            newNode.prev = historyTail;
            historyTail = newNode;
        }
    }

    boolean removeHistory(int bookId) {
        HistoryNode temp = historyHead;

        while (temp != null) {
            if (temp.book.bookId == bookId) {
                if (temp == historyHead) historyHead = temp.next;
                if (temp == historyTail) historyTail = temp.prev;

                if (temp.prev != null) temp.prev.next = temp.next;
                if (temp.next != null) temp.next.prev = temp.prev;

                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    void displayForward() {
        HistoryNode temp = historyHead;

        while (temp != null) {
            temp.book.display();
            System.out.print(" <-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    void displayBackward() {
        HistoryNode temp = historyTail;

        while (temp != null) {
            temp.book.display();
            System.out.print(" <-> ");
            temp = temp.prev;
        }
        System.out.println("null");
    }

    Book findBook(int id) {
        BookNode temp = head;

        while (temp != null) {
            if (temp.book.bookId == id) return temp.book;
            temp = temp.next;
        }
        return null;
    }
}

public class library {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LibraryManagement library = new LibraryManagement();
        ReturnStack stack = new ReturnStack();
        ReservationQueue queue = new ReservationQueue();

        // Book Input
        System.out.print("Enter number of books: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("\nEnter details of Book " + i);

            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Book Title: ");
            String title = sc.nextLine();

            System.out.print("Enter Author: ");
            String author = sc.nextLine();

            System.out.print("Enter Price: ");
            double price = sc.nextDouble();

            library.addBook(new Book(id, title, author, price));
        }

        // Task 1
        System.out.println("\nUnique Catalog:");
        library.head = library.removeDuplicates(library.head);
        library.displayBooks();

        // Task 2
        sc.nextLine();
        System.out.print("\nEnter title keyword to search: ");
        String query = sc.nextLine();

        System.out.println("\nRecursive Search Results:");
        int count = library.searchByTitleRecursive(library.head, query);
        System.out.println("Total Matches Found: " + count);

        // Task 3
        System.out.println("\n--- Browsing History ---");
        System.out.print("How many books to add in history: ");
        int h = sc.nextInt();

        for (int i = 1; i <= h; i++) {
            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();

            Book book = library.findBook(id);

            if (book != null) {
                library.addHistory(book);
            } else {
                System.out.println("Book not found!");
            }
        }

        System.out.println("Forward History:");
        library.displayForward();

        System.out.print("Enter Book ID to remove from history: ");
        int removeId = sc.nextInt();

        if (library.removeHistory(removeId)) {
            System.out.println("History removed successfully.");
        } else {
            System.out.println("Book not found in history.");
        }

        System.out.println("Backward History:");
        library.displayBackward();

        // Task 4
        System.out.println("\n--- Return Stack ---");
        System.out.print("Enter number of books to return: ");
        int r = sc.nextInt();

        for (int i = 1; i <= r; i++) {
            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();

            Book book = library.findBook(id);

            if (book != null) {
                stack.returnBook(book);
            } else {
                System.out.println("Book not found!");
            }
        }

        System.out.println("\nPeek Operation:");
        stack.peekTopReturn();

        System.out.println("\nProcess Return:");
        stack.processReturn();

        System.out.println("\nAfter Processing:");
        stack.peekTopReturn();

        // Task 5
        System.out.println("\n--- Reservation Queue ---");

        System.out.print("Enter number of customers: ");
        int c = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= c; i++) {
            System.out.print("Enter customer name: ");
            String name = sc.nextLine();
            queue.joinWaitlist(name);
        }

        System.out.println("\nDisplay Waitlist:");
        queue.displayWaitlist();

        System.out.println("\nAllocate Book:");
        queue.allocateBook();

        System.out.println("\nUpdated Waitlist:");
        queue.displayWaitlist();

        sc.close();
    }
}
