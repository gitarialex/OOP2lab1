
public class Main {

    public static void main(String[] args) {


        // ── Create a Sedan instance ───────────────────────────
        Sedan sedan = new Sedan("Toyota", "Camry", 2023, "Petrol");
        sedan.displayInfo();
        sedan.gas(40);

        // The Vehicle reference calls Sedan's overridden accelerate()
        Vehicle v = sedan;          
        v.accelerate(30);           
        v.accelerate(20);
        v.stop();

        
        // Calling the THREE overloaded versions of accelerate() on Sedan
        sedan.accelerate(25);               
        sedan.accelerate(30, 3);            
        sedan.accelerate("sport");          
        sedan.accelerate("eco");           

        sedan.openTrunk();
        sedan.closeTrunk();
        System.out.println("Fuel type: " + sedan.getFuelType());

       
        
        Vehicle[] fleet = {
            new Motorcycle("Yamaha", "MT-07", 2022, false),
            new Bus("Scania", "K410", 2021, 52),
            new SportsCar("Ferrari", "F8", 2023, "Premium Petrol", 3)
        };

        for (Vehicle vehicle : fleet) {
            System.out.println();
            vehicle.displayInfo();
            vehicle.gas(30);
            vehicle.accelerate(50);   
            vehicle.stop();
        }

      
    }
}