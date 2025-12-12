package homework40cars;

public class Car {
    private int yearOfManufacture;
    private double engineCapacity;
    private String model;

    public Car(String model, int yearOfManufacture, double engineCapacity) {
        this.model = model;
        this.yearOfManufacture = yearOfManufacture;
        this.engineCapacity = engineCapacity;
    }

    public int getYearOfManufacture() {
        return yearOfManufacture;
    }

    public double getEngineCapacity() {
        return engineCapacity;
    }

    @Override
    public String toString() {
        return model + " (" + yearOfManufacture + ", " + engineCapacity + "L)";
    }
}
