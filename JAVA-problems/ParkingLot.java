class Vehicle {

    String plate;
    String type;
    String ownerName;

    Vehicle(String plate) {
        this(plate, "Car");
    }

    Vehicle(String plate, String type) {
        this(plate, type, "Unknown");
    }

    Vehicle(String plate, String type, String ownerName) {
        this.plate = plate;
        this.type = type;
        this.ownerName = ownerName;
    }

    // Copy constructor
    Vehicle(Vehicle v) {
        this(v.plate, v.type, v.ownerName);
    }
}

class ParkingTicket {

    static final int VALET = 1;
    static final int COVERED = 2;
    static final int EV_CHARGING = 4;

    Vehicle vehicle;
    int extras;

    ParkingTicket(Vehicle vehicle, int extras) {
        this.vehicle = vehicle;
        this.extras = extras;
    }

    // Rate in paise per hour
    long getRate() {

        return vehicle.type.equalsIgnoreCase("Bike")
                ? 2000
                : vehicle.type.equalsIgnoreCase("EV")
                ? 3000
                : 5000;
    }

    // Calculate extra charges
    long getExtraCharges() {

        long extra = 0;

        if ((extras & VALET) != 0)
            extra += 2000;

        if ((extras & COVERED) != 0)
            extra += 1000;

        if ((extras & EV_CHARGING) != 0)
            extra += 3000;

        return extra;
    }

    // Method 1: Calculate by hours
    long calculateFee(int hours) {
        return calculateFee((long) hours * 60);
    }

    // Method 2: Calculate by minutes
    long calculateFee(long minutes) {

        if (minutes <= 0)
            return 0;

        // Round up to the next complete hour
        long hours = (minutes + 59) / 60;

        return hours * getRate() + getExtraCharges();
    }

    // Method 3: Calculate using entry and exit times
    long calculateFee(long entryTime, long exitTime) {

        if (exitTime < entryTime)
            throw new IllegalArgumentException("Invalid parking time");

        long minutes = (exitTime - entryTime) / 60000;

        return calculateFee(minutes);
    }

    // Method 4: Calculate with discount code
    long calculateFee(long minutes, String discountCode) {

        long fee = calculateFee(minutes);

        if ("SAVE10".equalsIgnoreCase(discountCode)) {
            fee = (fee * 90 + 50) / 100;
        }

        return fee;
    }

    void displayFee(long fee) {

        System.out.println("Vehicle: " + vehicle.plate);
        System.out.println("Type: " + vehicle.type);
        System.out.println("Owner: " + vehicle.ownerName);

        System.out.println("Parking Fee: Rs. "
                + fee / 100 + "."
                + String.format("%02d", fee % 100));

        System.out.println("--------------------");
    }
}

public class ParkingLot {

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01AB1234");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF9012", "Car", "Arun");
        Vehicle v4 = new Vehicle("TN04GH3456", "EV", "Kumar");

        // Copy constructor
        Vehicle v5 = new Vehicle(v3);
        v5.plate = "TN05IJ7890";

        ParkingTicket t1 = new ParkingTicket(v1, 0);
        ParkingTicket t2 = new ParkingTicket(v2, ParkingTicket.COVERED);
        ParkingTicket t3 = new ParkingTicket(v3, ParkingTicket.VALET);
        ParkingTicket t4 = new ParkingTicket(v4, ParkingTicket.EV_CHARGING);
        ParkingTicket t5 = new ParkingTicket(v5, ParkingTicket.COVERED);

        t1.displayFee(t1.calculateFee(2));

        t2.displayFee(t2.calculateFee(90L));

        t3.displayFee(t3.calculateFee(120L));

        long entry = 1000000L;
        long exit = entry + 180 * 60000L;

        t4.displayFee(t4.calculateFee(entry, exit));

        t5.displayFee(t5.calculateFee(240L, "SAVE10"));
    }
}