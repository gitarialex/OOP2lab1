public class Motorcycle extends Vehicle {

    private boolean hasSidecar;
    private double fuelLevel;

    public Motorcycle(String make, String model, int year, boolean hasSidecar) {
        super(make, model, year);
        this.hasSidecar = hasSidecar;
        this.fuelLevel  = 0;
    }

    @Override
    public void accelerate(double amount) {
        System.out.println("Motorcycle revs up! Accelerating by " + (amount * 1.3) + " km/h");
    }

    @Override
    public void stop() {
        System.out.println("Motorcycle brakes hard and comes to a stop.");
    }

    @Override
    public void gas(double litres) {
        fuelLevel += litres;
        System.out.println("Motorcycle fuelled up. Tank level: " + fuelLevel + " L");
    }

    public boolean isHasSidecar() { return hasSidecar; }
}