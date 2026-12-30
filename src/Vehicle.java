public abstract class Vehicle {
    private String brand;
    private int year;
    private Driver driver;

    protected Vehicle(String brand, int year) {
        if (brand == null || brand.isEmpty()) {
            brand = "Unknown";
        }
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println(getClass().getSimpleName() + ": " + brand + " (" + year + ")");
    }

    protected String getBrand() {
        return brand;
    }

    protected int getYear() {
        return year;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    void showDriver() {
        if (driver == null) {
            System.out.println("  " + brand + ": no driver assigned");
        } else {
            System.out.print("  " + brand + ": ");
            driver.displayDriverInfo();
        }
    }
}
