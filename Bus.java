public class Bus extends Vehicle {

    private int passengerCapacity;
    private int passengersOnBoard;
    private double fuelLevel;

    public Bus(String make, String model, int year, int passengerCapacity) {
        super(make, model, year);
        this.passengerCapacity = passengerCapacity;
        this.passengersOnBoard = 0;
        this.fuelLevel         = 0;
    }

    @Override
    public void accelerate(double amount) {
        System.out.println("Bus accelerates slowly by " + (amount * 0.6) + " km/h");
    }

    @Override
    public void stop() {
        System.out.println("Bus applies air brakes and comes to a stop.");
    }

    @Override
    public void gas(double litres) {
        fuelLevel += litres;
        System.out.println("Bus diesel tank topped up. Level: " + fuelLevel + " L");
    }

    public void boardPassenger() {
        if (passengersOnBoard < passengerCapacity) {
            passengersOnBoard++;
            System.out.println("Passenger boarded. Onboard: " + passengersOnBoard + "/" + passengerCapacity);
        } else {
            System.out.println("Bus is full!");
        }
    }

    public int getPassengerCapacity() { return passengerCapacity; }
}