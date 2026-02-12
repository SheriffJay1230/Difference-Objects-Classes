//Name: Jose Antigua
//Student ID: 900966421

public class Phone{
    private String brand;
    private String model;
    private int year;

    public Phone(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year; 
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand +
                           ", Model: " + model +
                           ", Year: " + year);
    }
}