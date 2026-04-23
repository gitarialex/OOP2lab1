public class Sedan extends Vehicle implements Automobile {

    private String  fuelType;
    private boolean trunkOpen;
    private double  fuelLevel;

    public Sedan(String make, String model, int year, String fuelType) {
        super(make, model, year);
        this.fuelType  = fuelType;
        this.trunkOpen = false;
        this.fuelLevel = 0;
    }

    
    @Override
    public void accelerate(double amount) {
        System.out.println("Sedan accelerates smoothly by " + amount + " km/h");
    }

    public void accelerate(double amount, int gear) {
        System.out.println("Sedan accelerates in gear " + gear
                + " by " + (amount * gear * 0.5) + " km/h");
    }

    public void accelerate(String mode) {
        switch (mode.toLowerCase()) {
            case "sport":
                System.out.println("Sedan launches in SPORT mode! +40 km/h");
                break;
            case "eco":
                System.out.println("Sedan cruises in ECO mode. +10 km/h");
                break;
            default:
                System.out.println("Sedan accelerates in standard mode. +20 km/h");
        }
    }

    @Override
    public void stop() {
        System.out.println("Sedan brakes gently and comes to a stop.");
    }

    @Override
    public void gas(double litres) {
        fuelLevel += litres;
        System.out.println("Sedan refuelled with " + litres + " L. Total: " + fuelLevel + " L");
    }

    @Override
    public void openTrunk() {
        trunkOpen = true;
        System.out.println("Sedan trunk opened.");
    }

    @Override
    public void closeTrunk() {
        trunkOpen = false;
        System.out.println("Sedan trunk closed.");
    }

    @Override
    public String getFuelType() { return fuelType; }
}