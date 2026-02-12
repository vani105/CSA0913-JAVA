import java.util.*;

class Vehicle {
    int id;
    String name;
    boolean available;
    boolean underMaintenance;

    Vehicle(int id, String name) {
        this.id = id;
        this.name = name;
        this.available = true;
        this.underMaintenance = false;
    }
}

class Booking {
    int bookingId;
    String customerName;
    Vehicle vehicle;
    int days;
    double totalAmount;

    Booking(int bookingId, String customerName, Vehicle vehicle, int days, double totalAmount) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.vehicle = vehicle;
        this.days = days;
        this.totalAmount = totalAmount;
    }
}

public class VehicleRentalSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Vehicle> vehicles = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static int bookingCounter = 1;

    public static void main(String[] args) {

        // Preloaded vehicles (Fleet Management)
        vehicles.add(new Vehicle(1, "Honda City"));
        vehicles.add(new Vehicle(2, "Hyundai Creta"));
        vehicles.add(new Vehicle(3, "Royal Enfield Bike"));

        int choice;
        do {
            System.out.println("\n=== VEHICLE RENTAL SYSTEM ===");
            System.out.println("1. View Vehicle Catalog");
            System.out.println("2. Book a Vehicle");
            System.out.println("3. View Rental Agreements");
            System.out.println("4. Payment & Damage Deposit");
            System.out.println("5. Maintenance Management");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1 -> viewVehicles();
                case 2 -> bookVehicle();
                case 3 -> viewBookings();
                case 4 -> paymentModule();
                case 5 -> maintenanceModule();
                case 6 -> System.out.println("Thank you for using Vehicle Rental System!");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    // MODULE 1: Vehicle Catalog & Availability
    static void viewVehicles() {
        System.out.println("\n--- Vehicle Catalog ---");
        for (Vehicle v : vehicles) {
            System.out.println("ID: " + v.id + " | Name: " + v.name +
                    " | Available: " + v.available +
                    " | Maintenance: " + v.underMaintenance);
        }
    }

    // MODULE 2: Booking & Reservation
    static void bookVehicle() {
        System.out.print("\nEnter Customer Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        viewVehicles();
        System.out.print("Enter Vehicle ID to Book: ");
        int vid = sc.nextInt();

        for (Vehicle v : vehicles) {
            if (v.id == vid && v.available && !v.underMaintenance) {
                System.out.print("Enter number of rental days: ");
                int days = sc.nextInt();

                double rentPerDay = 1000;
                double deposit = 5000;
                double total = (days * rentPerDay) + deposit;

                v.available = false;

                bookings.add(new Booking(bookingCounter++, name, v, days, total));
                System.out.println("Vehicle booked successfully!");
                System.out.println("Rental Agreement Generated.");
                return;
            }
        }
        System.out.println("Vehicle not available!");
    }

    // MODULE 3: Rental Agreement & Documentation
    static void viewBookings() {
        System.out.println("\n--- Rental Agreements ---");
        for (Booking b : bookings) {
            System.out.println("Booking ID: " + b.bookingId +
                    " | Customer: " + b.customerName +
                    " | Vehicle: " + b.vehicle.name +
                    " | Days: " + b.days +
                    " | Amount: ₹" + b.totalAmount);
        }
    }

    // MODULE 4: Payment & Damage Deposit
    static void paymentModule() {
        System.out.println("\nPayment Rules:");
        System.out.println("- Rent per day: ₹1000");
        System.out.println("- Refundable Damage Deposit: ₹5000");
        System.out.println("Payment accepted successfully (Simulation)");
    }

    // MODULE 5: Maintenance Tracking & Fleet Management
    static void maintenanceModule() {
        viewVehicles();
        System.out.print("Enter Vehicle ID for Maintenance: ");
        int id = sc.nextInt();

        for (Vehicle v : vehicles) {
            if (v.id == id) {
                v.underMaintenance = true;
                v.available = false;
                System.out.println("Vehicle sent for maintenance.");
                return;
            }
        }
        System.out.println("Vehicle not found!");
    }
}
 