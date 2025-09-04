/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package salonbookingsystem;

/**
 *
 * @author Lerato
 */
public class Massage extends Services {
    
    public Massage(String ServiceName, double Price) {
        super(ServiceName, Price);
    }
    @Override
    public String getServiceDetails() {
        return "Massage Service: " + getServiceName() + " | Price: $" + getPrice();
}
     private int durationMinutes; // duration of massage in minutes

    public void setDuration(int minutes) {
        this.durationMinutes = minutes;
    }

    public int getDuration() {
        return durationMinutes;
}
}