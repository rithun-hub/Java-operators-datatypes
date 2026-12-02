class Report {

    String title;
    String author;
    int pages;
    String format;
    String colour;

    // Approach 1: Telescoping Constructors

    Report(String title) {

        this(title, "Unknown", 1, "PDF", "Black");
    }

    Report(String title, String author) {

        this(title, author, 1, "PDF", "Black");
    }

    Report(String title, String author, int pages) {

        this(title, author, pages, "PDF", "Black");
    }

    Report(String title, String author,
           int pages, String format, String colour) {

        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }

    // Approach 2: Static Factory Methods

    private Report(ReportBuilder b) {

        this(b.title, b.author, b.pages,
             b.format, b.colour);
    }

    static Report quick(String title) {

        return new Report(title, "Unknown",
                          1, "PDF", "Black");
    }

    static Report full(String title, String author, int pages) {

        return new Report(title, author,
                          pages, "PDF", "Black");
    }

    // Approach 3: Builder Pattern

    static class ReportBuilder {

        String title;
        String author = "Unknown";
        int pages = 1;
        String format = "PDF";
        String colour = "Black";

        ReportBuilder(String title) {

            this.title = title;
        }

        ReportBuilder author(String author) {

            this.author = author;
            return this;
        }

        ReportBuilder pages(int pages) {

            this.pages = pages;
            return this;
        }

        ReportBuilder format(String format) {

            this.format = format;
            return this;
        }

        ReportBuilder colour(String colour) {

            this.colour = colour;
            return this;
        }

        Report build() {

            return new Report(this);
        }
    }

    void display() {

        System.out.println("\nTitle: " + title);
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
        System.out.println("Format: " + format);
        System.out.println("Colour: " + colour);
    }

    public static void main(String[] args) {

        // 1. Telescoping Constructor

        Report r1 = new Report(
                "Java Report",
                "Arun",
                50,
                "PDF",
                "Black"
        );

        // 2. Factory Method

        Report r2 = Report.full(
                "Java Report", "Arun", 50
        );

        // 3. Builder Pattern

        Report r3 = new ReportBuilder("Java Report")
                .author("Arun")
                .pages(50)
                .format("PDF")
                .colour("Black")
                .build();

        System.out.println("Telescoping Constructor:");
        r1.display();

        System.out.println("\nFactory Method:");
        r2.display();

        System.out.println("\nBuilder Pattern:");
        r3.display();
    }
}