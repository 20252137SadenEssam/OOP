class Vehicle {
    private String brand, model;
    private int year;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public double calculateRentalPrice(int days) { return days * 50; }
    public double calculateRentalPrice(int days, double discount) { return days * 50 - discount; }

    public void displayDetails() {
        System.out.println(brand + " " + model + " " + year);
    }

    public String toString() { return "Vehicle: " + brand + " " + model + " " + year; }
}

class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String brand, String model, int year, int numberOfDoors) {
        super(brand, model, year);
        this.numberOfDoors = numberOfDoors;
    }

    public double calculateRentalPrice(int days) { return days * 80; }

    public void displayDetails() {
        super.displayDetails();
        System.out.println("Doors: " + numberOfDoors);
    }

    public String toString() { return "Car: " + getBrand() + " " + getModel() + ", Doors: " + numberOfDoors; }
}

class Motorcycle extends Vehicle {
    private int engineCapacity;

    public Motorcycle(String brand, String model, int year, int engineCapacity) {
        super(brand, model, year);
        this.engineCapacity = engineCapacity;
    }

    public double calculateRentalPrice(int days) { return days * 40; }

    public void displayDetails() {
        super.displayDetails();
        System.out.println("Engine: " + engineCapacity);
    }

    public String toString() { return "Motorcycle: " + getBrand() + " " + getModel() + ", Engine: " + engineCapacity; }
}

public class Q1 {
    public static void main(String[] args) {
        Car car = new Car("Toyota", "Corolla", 2022, 4);
        Motorcycle moto = new Motorcycle("Honda", "CBR", 2021, 600);

        car.displayDetails();
        moto.displayDetails();

        System.out.println(car.calculateRentalPrice(3));
        System.out.println(moto.calculateRentalPrice(3));

        System.out.println(car.calculateRentalPrice(3, 20));
        System.out.println(moto.calculateRentalPrice(3, 20));

        System.out.println(car);
        System.out.println(moto);
    }
}