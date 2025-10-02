// Car.java
public class Car {
    private String model;
    private String plateNumber;
    private boolean isRented;

    // Constructor 
    public Car(String model, String plateNumber) {
        this.model = model;
        this.plateNumber = plateNumber;
        this.isRented = false; // default: car is not rented
    }

    // Getters (to see details)
    public String getModel() {
        return model;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public boolean isRented() {
        return isRented;
    }

    // Rent the car
    public void rentCar() {
        if (!isRented) {
            isRented = true;
            System.out.println(model + " (" + plateNumber + ") has been rented.");
        } else {
            System.out.println(model + " is already rented!");
        }
    }

    // Return the car
    public void returnCar() {
        if (isRented) {
            isRented = false;
            System.out.println(model + " has been returned.");
        } else {
            System.out.println(model + " was not rented.");
        }
    }
}
