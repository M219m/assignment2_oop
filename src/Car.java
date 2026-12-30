public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println(getBrand() + " car: engine started, " + fuelType + " engine is running");
    }

    @Override
    public void stopEngine() {
        System.out.println(getBrand() + " car: engine stopped");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  doors: " + doors + ", fuel: " + fuelType);
    }
}
