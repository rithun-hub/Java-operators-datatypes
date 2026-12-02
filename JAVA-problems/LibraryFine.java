class Book {

    String title;
    String author;
    int finePerDay;

    // Constructor 1
    Book(String title) {
        this(title, "Unknown");
    }

    // Constructor 2
    Book(String title, String author) {
        this(title, author, 5);
    }

    // Constructor 3
    Book(String title, String author, int finePerDay) {
        this.title = title;
        this.author = author;
        this.finePerDay = finePerDay;
    }

    void display() {
        System.out.println(title + " by " + author);
    }
}

class Member {

    String name;

    Member(String name) {
        this.name = name;
    }

    // Method 1
    void borrow(Book b) {
        System.out.println(name + " borrowed:");
        b.display();
    }

    // Method 2
    void borrow(Book b, int days) {
        System.out.println(name + " borrowed "
                + b.title + " for " + days + " days.");
    }

    // Method 3: Varargs
    void borrow(Book... books) {

        System.out.println(name + " borrowed multiple books:");

        for (Book b : books) {
            b.display();
        }
    }

    // Fine calculation for int days
    long calculateFine(int days) {

        int extraDays = days > 7 ? days - 7 : 0;

        return extraDays * 5L;
    }

    // Fine calculation for milliseconds
    long calculateFine(long milliseconds) {

        long days = (milliseconds + 86400000L - 1)
                / 86400000L;

        return calculateFine((int) days);
    }

    // Fine calculation for premium members
    long calculateFine(int days, boolean isPremiumMember) {

        long fine = calculateFine(days);

        if (isPremiumMember) {
            fine = (fine * 50 + 50) / 100;
        }

        return fine;
    }
}

public class LibraryFine {

    public static void main(String[] args) {

        Book b1 = new Book("Java Programming");

        Book b2 = new Book(
                "Python Programming",
                "James"
        );

        Book b3 = new Book(
                "C Programming",
                "Dennis",
                10
        );

        Member m = new Member("Arun");

        System.out.println("BOOK BORROWING");
        System.out.println("--------------------");

        // Calls borrow(Book)
        m.borrow(b1);

        // Calls borrow(Book, int)
        m.borrow(b2, 10);

        // Calls borrow(Book...) varargs
        m.borrow(b1, b2, b3);

        System.out.println("\nFINE CALCULATION");
        System.out.println("--------------------");

        // Calls calculateFine(int)
        System.out.println("Normal Fine: Rs. "
                + m.calculateFine(10));

        // short is widened to int
        short days = 12;

        System.out.println("Fine using short: Rs. "
                + m.calculateFine(days));

        // Calls calculateFine(long)
        long milliseconds = 10L * 86400000L;

        System.out.println("Fine using milliseconds: Rs. "
                + m.calculateFine(milliseconds));

        // Calls calculateFine(int, boolean)
        System.out.println("Premium Fine: Rs. "
                + m.calculateFine(10, true));
    }
}