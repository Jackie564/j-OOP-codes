// Main.java
public class Main {
    public static void main(String[] args) {
        // Create agency
        RentalAgency agency = new RentalAgency("Super Car Rentals");

        // Create cars
        Car car1 = new Car("Mercedes Benz", "KDA123");
        Car car2 = new Car("Honda Civic", "KBW456");
        Car car3 = new Car("BMW 76e", "KDW789");

        // Add cars to agency
        agency.addCar(car1);
        agency.addCar(car2);
        agency.addCar(car3);

        // Create customers
        Customer cust1 = new Customer("Jackie", "LIc831");
        Customer cust2 = new Customer("Juan", "LIC310");

        // Add customers
        agency.addCustomer(cust1);
        agency.addCustomer(cust2);

        // Show all cars
        agency.showCars();

        // Rent a car
        agency.rentCar("KDA123", cust1);

        // Show cars after renting
        agency.showCars();

        // Return car
        agency.returnCar("KDA123");

        // Show cars after return
        agency.showCars();
    }
}
