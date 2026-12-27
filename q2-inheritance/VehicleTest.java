//Name: Prince Kyei Baffour
//Student ID: 22440987
//Question 2

public class VehicleTest {
public static void main(String[] args) {
Vehicle[] vehicles = new Vehicle[] {
new Trotro("GR-1234-24", 15, 3.00, "Accra-Circle"),
 new Taxi("GR-5678-24", 5.00, true),
new IntercityBus("GR-9012-24", 45, 10.00, "STC"),
 new VipBus("GR-3456-24", 30, 15.00, "VIP Express", true)
};

for (Vehicle v : vehicles) {
 System.out.println(v.getDetails());
System.out.println("Fare for 20 km: GHS " + String.format("%.2f", v.calculateFare(20.0)));
 System.out.println();
  }
     }
}
                                                            
                                                        
           
        
