public class Main {

    public static void main(String[] args) {

        Driver driver1 = new Driver("Mahdi Rezaie", "DL-3002");
        Driver driver2 = new Driver("Ahmad Ali", "DL-1001");
        Driver driver3 = new Driver("Sara Noor", "DL-2002");

        Vehicle car = new Car("Toyota", 2021, 4, "Petrol");
        Vehicle motorcycle = new Motorcycle("Honda", 2019, false);
        Vehicle truck = new Truck("Volvo", 2018, 12.5, 6);

        car.setDriver(driver1);


        motorcycle.setDriver(driver2);
        truck.setDriver(driver3);

        Vehicle[] vehicles = new Vehicle[3];
        vehicles[0] = car;
        vehicles[1] = motorcycle;
        vehicles[2] = truck;

        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            System.out.println("---------------------------");
        }
    }
}

