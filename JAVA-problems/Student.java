class Student {

    int rollNo;
    String name;
    String course;
    double fees;
    String email;

    // Main constructor
    Student(int rollNo, String name,
            String course, double fees, String email) {

        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }

    // Constructor 1
    Student(int rollNo, String name) {

        this(rollNo, name, "General", 50000.0,
             name.toLowerCase().replace(" ", "") + "@college.com");
    }

    // Constructor 2
    Student(int rollNo, String name, String course) {

        this(rollNo, name, course, 50000.0,
             name.toLowerCase().replace(" ", "") + "@college.com");
    }

    // Constructor 3
    Student(int rollNo, String name,
            String course, double fees) {

        this(rollNo, name, course, fees,
             name.toLowerCase().replace(" ", "") + "@college.com");
    }

    // Copy constructor
    Student(Student s) {

        this(s.rollNo, s.name, s.course, s.fees, s.email);
    }

    void display() {

        System.out.println("\nRoll Number: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Fees: " + fees);
        System.out.println("Email: " + email);
    }

    public static void main(String[] args) {

        Student s1 = new Student(101, "Arun");

        Student s2 = new Student(102, "Bala", "Java");

        Student s3 = new Student(103, "Charan",
                                 "Python", 60000);

        Student s4 = new Student(104, "David",
                                 "IT", 70000,
                                 "david@gmail.com");

        Student s5 = new Student(s1);

        System.out.println("Original Student:");
        s1.display();

        System.out.println("\nCopied Student:");
        s5.display();

        // Modify original
        s1.name = "Arun Kumar";

        System.out.println("\nAfter Modifying Original:");

        s1.display();

        System.out.println("\nCopy Remains Unchanged:");

        s5.display();
    }
}