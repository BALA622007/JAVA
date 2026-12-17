class Vehicle {
    private static int totalVehicles = 0;
    private final String registrationNumber;
    private final String vehicleType;

    Vehicle(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
        totalVehicles++;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber
                + " | Vehicle Type: " + vehicleType);
    }

    static int getTotalVehicles() {
        return totalVehicles;
    }

    static boolean sameCategory(Vehicle v1, Vehicle v2) {
        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }
}

public class Q07_VehicleRentalManagement {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN 37 AB 1234", "Car");
        Vehicle v2 = new Vehicle("TN 38 CD 5678", "Bike");
        Vehicle v3 = new Vehicle("TN 39 EF 9012", "Car");
        Vehicle v4 = new Vehicle("TN 40 GH 3456", "Van");

        v1.display();
        v2.display();
        v3.display();
        v4.display();

        System.out.println("Total Registered Vehicles: " + Vehicle.getTotalVehicles());
        System.out.println("v1 and v3 same category? " + Vehicle.sameCategory(v1, v3));
        System.out.println("v1 and v2 same category? " + Vehicle.sameCategory(v1, v2));
    }
}
