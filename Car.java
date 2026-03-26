public class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String model, int year, double basePrice, int numberOfDoors) {
        super(model, year, basePrice);
        setNumberOfDoors(numberOfDoors);
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        if (numberOfDoors < 2 || numberOfDoors > 5) {
            throw new IllegalArgumentException("Number of doors must be between 2 and 5.");
        }
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public double calculateInsuranceFee() {
        // Example: basePrice * 0.02 * (1 + age/10)
        int age = getAge(java.time.Year.now().getValue());
        return getBasePrice() * 0.02 * (1 + age / 10.0);
    }

    @Override
    public void performService() {
        System.out.println("Car " + getModel() + " (ID: " + getId() + ") serviced. Oil change and tire rotation.");
    }

    @Override
    public int getServiceIntervalKm() {
        return 10000; // km
    }

    @Override
    public String toString() {
        return super.toString() + ", Car [doors=" + numberOfDoors + "]";
    }
}