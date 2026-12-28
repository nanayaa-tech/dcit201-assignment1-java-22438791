// Ofei Sally Asor Nana Yaa - 22438791
// Question 2 - Inheritance

public class VehicleTest {

    public static void main(String[] args) {


        Vehicle[] vehicles = {

                new Trotro("GA-3345-26", 15, 5.00,
                        "Madina - Tema"),

                new Taxi("GS-5417-25", 10.00, true),

                new IntercityBus("AS-1995-25", 45, 20.00,
                        "STC"),

                new VipBus("BA-2546-25", 40, 30.00,
                        "VIP Jeoun", true)
        };

        double distance = 20.0;

        System.out.println("TRANSPORT FARE REPORT");
        System.out.println("=====================");

        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf("Fare for %.0f km: GHS %.2f%n",
                    distance, vehicle.calculateFare(distance));

            System.out.println("---------------------");
        }
    }
}
