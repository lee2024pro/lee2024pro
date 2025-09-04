
package salonbookingsystem;

/**
 *
 * @author Lerato
 */
public class Waxing extends Services{
    
    public Waxing(String ServiceName, double Price) {
        super(ServiceName, Price);
    }
    @Override
    public String getServiceDetails() {
        return "Waxing Service: " + getServiceName() + " | Price: $" + getPrice();
    }
       private String area;
// method to get the arear to waxed
    public void setArea(String area) {
        this.area = area;
    }

    public String getArea() {
        return area;
}
}