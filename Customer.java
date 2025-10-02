// Customer.java
public class Customer {
    private String name;
    private String licenseNumber;

    // Constructor
    public Customer(String name, String licenseNumber) {
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    // Show customer info
    public void displayInfo() {
        System.out.println("Customer: " + name + ", License: " + licenseNumber);
    }

    public String getName() {
        return name;
    }
}
