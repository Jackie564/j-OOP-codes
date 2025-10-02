// RentalAgency.java
import java.util.ArrayList;

public class RentalAgency {
    private String agencyName;
    private ArrayList<Car> cars; // list of cars
    private ArrayList<Customer> customers; // list of customers

    // Constructor
    public RentalAgency(String agencyName) {
        this.agencyName = agencyName;
        cars = new ArrayList<>();
        customers = new ArrayList<>();
    }

    // Add a car to the agency
    public void addCar(Car car) {
        cars.add(car);
    }

    // Register a customer
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    // Rent a car to a customer
    public void rentCar(String plateNumber, Customer customer) {
        for (Car car : cars) {
            if (car.getPlateNumber().equals(plateNumber) && !car.isRented()) {
                System.out.println(customer.getName() + " is renting car: " + car.getModel());
                car.rentCar();
                return;
            }
        }
        System.out.println("Car not available for rent.");
    }

    // Return a car
    public void returnCar(String plateNumber) {
        for (Car car : cars) {
            if (car.getPlateNumber().equals(plateNumber) && car.isRented()) {
                car.returnCar();
                return;
            }
        }
        System.out.println("Car not found or was not rented.");
    }

    // Show all cars
    public void showCars() {
        System.out.println("Cars in " + agencyName + ":");
        for (Car car : cars) {
            System.out.println(car.getModel() + " (" + car.getPlateNumber() + ") - " 
                               + (car.isRented() ? "Rented" : "Available"));
        }
    }
}

