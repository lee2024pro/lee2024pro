
package salonbookingsystem;

/**
 *
 * @author Lerato
 */
public class NailCare extends  Services{
    
    public NailCare(String serviceName, double price) {
        super(serviceName, price);
    }
    String type;// Manicur or pedicure
    public NailCare(String serviceName, double price, String type) {
        super(serviceName, price);
        this.type = type; 
    }
   public String getType() {
        return type;
    }

    // Override to display type in get serivice detalis
    @Override
    public String getServiceDetails() {
        return "Nail Care Service: " + getServiceName() + " (" + type + ") | Price: $" + getPrice();
    }
 
    

}
    
