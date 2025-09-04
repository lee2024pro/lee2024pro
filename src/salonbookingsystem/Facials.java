
package salonbookingsystem;

/**
 *
 * @author Lerato
 */
public class Facials extends Services {
     private String facialType;
    public Facials(String serviceName, double price) {
        super(serviceName, price);
        
   
        
    }
    public void setFacialType(String facialType) {
        this.facialType = facialType;
    }

    
    public String getFacialType() { // Deep cleanse, Anti-aging
        return facialType;
    }

    // Override to display facial type in service details
    @Override
    public String getServiceDetails() {
        return "Facial Service: " + getServiceName() + " (" + facialType + ") | Price: $" + getPrice();
    }
    
}
