public class Bus extends Vehicle {
    private int passengerCapacity;

    public Bus(String model, int year, double basePrice, int passengerCapacity) {
        super(model, year, basePrice);
        setPassengerCapacity(passengerCapacity);
    }

    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    public void setPassengerCapacity(int passengerCapacity) {
        if (passengerCapacity < 10) {
            throw new IllegalArgumentException("Passenger capacity must be at least 10.");
        }
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public double calculateInsuranceFee() {
        // Example: basePrice * 0.03 + capacity * 50
        return getBasePrice() * 0.03 + passengerCapacity * 50;
    }

    @Override
    public void performService() {
        System.out.println("Bus " + getModel() + " (ID: " + getId() + ") serviced. Engine check and brake inspection.");
    }

    @Override
    public int getServiceIntervalKm() {
        return 15000; // km
    }

    @Override
    public String toString() {
        return super.toString() + ", Bus [capacity=" + passengerCapacity + "]";
    }
}