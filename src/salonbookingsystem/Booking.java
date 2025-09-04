
package salonbookingsystem;
import java.util.ArrayList;
import java.util.Arrays;
/**
 *
 * @author Lerato
 */
public class Booking  {
    // ✅ FIXED METHOD
    public static void displayAllBookings(ArrayList<Booking> bookings) {
        if (bookings == null || bookings.isEmpty()) {
            System.out.println("No bookings available.");
        } else {
            System.out.println("\n===== All Bookings =====");
            for (Booking b : bookings) {
                b.displayBooking();
            }
            System.out.println("========================");
        }
    }
   private String name;
    private String phoneNumber;
    private String service;

    public Booking(String name, String phoneNumber, Services selectedService) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.service = service;
    }

    public void displayBooking() {
        System.out.println("--- Booking Details ---");
        System.out.println("Customer: " + name);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Service: " +  service);
        System.out.println("------------------------");
    }
    public static void displayAllBookings(ArrayList<Booking> bookings, int Booking) {
       
        for (int i = 0; i < Booking; i++) {
            bookings.get(i).displayBooking();

        }
    }
   public static int addBooking(Booking[] bookings, int total, Booking newBooking) {
        if (total < bookings.length) {
            bookings[total] = newBooking;
            return total + 1;
        } else {
            System.out.println("Booking list is full!");
            return total; 
}
   }
}
