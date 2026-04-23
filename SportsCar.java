public class SportsCar extends Vehicle implements Automobile {

    private String  fuelType;
    private boolean trunkOpen;
    private int     turboBoostLevel; // 1–3
    private double  fuelLevel;

    public SportsCar(String make, String model, int year,
                     String fuelType, int turboBoostLevel) {
        super(make, model, year);
        this.fuelType        = fuelType;
        this.trunkOpen       = false;
        this.turboBoostLevel = turboBoostLevel;
        this.fuelLevel       = 0;
    }

    @Override
    public void accelerate(double amount) {
        double boosted = amount * (1 + turboBoostLevel * 0.4);
        System.out.println("SportsCar TURBO BOOST x" + turboBoostLevel
                + "! Accelerating by " + boosted + " km/h");
    }

    @Override
    public void stop() {
        System.out.println("SportsCar hits the brakes hard and comes to a stop.");
    }

    @Override
    public void gas(double litres) {
        fuelLevel += litres;
        System.out.println("SportsCar premium fuel added: " + litres + " L. Tank: " + fuelLevel + " L");
    }

    @Override
    public void openTrunk() {
        trunkOpen = true;
        System.out.println("SportsCar frunk (front trunk) opened.");
    }

    @Override
    public void closeTrunk() {
        trunkOpen = false;
        System.out.println("SportsCar frunk closed.");
    }

    @Override
    public String getFuelType() { return fuelType; }

    public int getTurboBoostLevel() { return turboBoostLevel; }
}