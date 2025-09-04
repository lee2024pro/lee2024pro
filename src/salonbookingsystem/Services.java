
package salonbookingsystem;
import java.util.Scanner;

/**
 *
 * @author Lerato
 */
public class Services {


    public Services(String serviceName, double price) {
        this.serviceName = serviceName;
        this.price = price;
    }
 
private final String serviceName;
private final double price;
 




public String getServiceName() {
return serviceName;
}


public double getPrice() {
return price;
}

// method created to get servise details
public String getServiceDetails() {
return serviceName + " - $" + price;
}
 public static void showServices(Services[] services) {
        System.out.println("Available services:");
        for (Services s : services) {
            System.out.println(s.getServiceDetails());
}
 }
    public static boolean isServiceAvailable(Services[] services, String name) {
        for (Services s : services) {
            if (s.getServiceName().equalsIgnoreCase(name)){  }
        }
        return true; // service found
        }

    
}