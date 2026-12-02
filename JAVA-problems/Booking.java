class Booking {

    private final String guestName;
    private final int roomNumber;
    private final String[] services;

    // Constructor
    Booking(String guestName, int roomNumber,
            String[] services) {

        this.guestName = guestName;
        this.roomNumber = roomNumber;

        this.services = services.clone();
    }

    // Copy constructor
    Booking(Booking b) {

        this(b.guestName, b.roomNumber, b.services);
    }

    // Getters
    public String getGuestName() {
        return guestName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String[] getServices() {
        return services.clone();
    }

    void display() {

        System.out.println("Guest: " + guestName);

        System.out.println("Room: " + roomNumber);

        System.out.println("Services:");

        for (String service : services) {

            System.out.println(service);
        }
    }

    public static void main(String[] args) {

        String[] originalServices = {
            "Breakfast",
            "Spa",
            "Swimming Pool"
        };

        Booking b1 = new Booking(
                "Arun", 101, originalServices);

        // Attempt to modify original array
        originalServices[0] = "Changed";

        // Attempt to modify getter array
        String[] copy = b1.getServices();

        copy[1] = "Changed Again";

        System.out.println("Original Booking:");

        b1.display();

        // Create independent booking
        Booking b2 = new Booking(b1);

        System.out.println("\nCopied Booking:");

        b2.display();
    }
}