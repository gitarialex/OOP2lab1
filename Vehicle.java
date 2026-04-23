public abstract class Vehicle {

    protected String make;
    protected String model;
    protected int year;

    public Vehicle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public abstract void accelerate(double amount);
    public abstract void stop();
    public abstract void gas(double litres);

    public void displayInfo() {
        System.out.println(year + " " + make + " " + model);
    }

    public String getMake()  { return make; }
    public String getModel() { return model; }
    public int    getYear()  { return year; }
}

