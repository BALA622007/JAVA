class Vehicle {
    protected String model;

    Vehicle(String model) {
        this.model = model;
    }

    protected void startEngine() {
        System.out.println("Vehicle engine started.");
    }

    protected double calculateMileage() {
        return 0.0;
    }

    public void displayVehicleDetails() {
        System.out.println("Vehicle Model: " + model);
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle servicing started.");
    }

    void showDetails() {
        displayVehicleDetails();
        System.out.println("Mileage: " + calculateMileage());
    }
}

class PetrolCar extends Vehicle {
    PetrolCar(String model) {
        super(model);
    }

    @Override
    public void startEngine() {
        System.out.println("Petrol engine ignition started.");
    }

    @Override
    public double calculateMileage() {
        return 18.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Petrol Car: " + model);
    }
}

class ElectricCar extends Vehicle {
    ElectricCar(String model) {
        super(model);
    }

    @Override
    public void startEngine() {
        System.out.println("Electric motor activated.");
    }

    @Override
    public double calculateMileage() {
        return 6.2;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Electric Car: " + model);
    }
}

class HybridCar extends Vehicle {
    HybridCar(String model) {
        super(model);
    }

    @Override
    public void startEngine() {
        System.out.println("Petrol engine and electric motor are ready.");
    }

    @Override
    public double calculateMileage() {
        return 25.0;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Hybrid Car: " + model);
    }
}

public class Q05_VehicleControlOverriding {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new PetrolCar("Honda City"),
            new ElectricCar("Tata Nexon EV"),
            new HybridCar("Toyota Hyryder")
        };

        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.showDetails();
            vehicle.serviceVehicle();
            System.out.println();
        }

        System.out.println("protected to private is invalid: visibility is reduced.");
        System.out.println("protected to public is valid: visibility is widened.");
        System.out.println("public to protected is invalid: visibility is reduced.");
        System.out.println("A final method cannot be overridden.");
    }
}
