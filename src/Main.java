public class Main {
    public static void main(String[] args) {
        Driver arman = new Driver("Arman", "KZ-1001");
        Driver dana = new Driver("Dana", "KZ-2002");

        Car car = new Car("Toyota", 2020, 4, "petrol");
        Motorcycle moto = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("Volvo", 2018, 12.5, 3);
        Car spare = new Car("Kia", 2022, 4, "diesel");

        car.setDriver(arman);
        moto.setDriver(arman);
        truck.setDriver(dana);

        Vehicle[] vehicles = {car, moto, truck, spare};

        System.out.println("=== Vehicles ===");
        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            System.out.println();
        }

        System.out.println("=== Drivers ===");
        for (Vehicle v : vehicles) {
            v.showDriver();
        }
    }
}
