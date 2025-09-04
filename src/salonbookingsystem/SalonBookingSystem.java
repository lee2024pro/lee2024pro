
package salonbookingsystem;
import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author Lerato
 */
public class SalonBookingSystem {

   
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

          ArrayList<Booking> bookings = new ArrayList<>();

        // Create available services
        Services[] salonServices = {
            new Massage("Swedish Massage", 150.0),
            new Waxing("Full Body Wax", 100.0),
            new NailCare("Nail Care", 50.0, "Manicure"),
            new NailCare("Nail Care", 80.0, "Pedicure"),
            new Facials("Luxury Facial", 120.0),
            new Facials("Deep Cleansing Facial", 100.0)
        };

        boolean running = true;

        while (running) {
            System.out.println("\n--- Salon Booking System ---");
            System.out.println("1. Book a Massage");
            System.out.println("2. Book a Waxing");
            System.out.println("3. Book a Manicure");
            System.out.println("4. Book a Pedicure");
            System.out.println("5. Book a Facial (Anti-Aging)");
            System.out.println("6. Book a Facial (Deep Cleansing)");
            System.out.println("7. Show All Bookings");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            Services selectedService = null;

            switch (choice) {
                case 1:
                    selectedService = salonServices[0];
                    break;
                case 2:
                    selectedService = salonServices[1];
                    break;
                case 3:
                    selectedService = salonServices[2];
                    break;
                case 4:
                    selectedService = salonServices[3];
                    break;
                case 5:
                    selectedService = salonServices[4];
                    break;
                case 6:
                    selectedService = salonServices[5];
                    break;
                case 7:
                    System.out.println("\n--- All Bookings ---");
                    Booking.displayAllBookings(bookings);
                    continue; // skip booking flow
                case 8:
                    System.out.println("Goodbye!");
                    running = false;
                    continue;
                default:
                    System.out.println("Invalid choice. Try again.");
                    continue;
            }

            // Booking flow
            System.out.print("Enter your name: ");
            String name = sc.nextLine();

            System.out.print("Enter your phone number: ");
            String phone = sc.nextLine();}
    }
  public static void displayAllBookings(ArrayList<Booking> bookings) {
        if (bookings.isEmpty()) {
            System.out.println("(no bookings yet)");
            return;
        }
        for (Booking b : bookings) {
            b.displayBooking();
        }
    }

    // (Optional) keep the array version too, if you still use arrays elsewhere
    public static void displayAllBookings(Booking[] bookings, int count) {
        for (int i = 0; i < count; i++) {
            bookings[i].displayBooking();
        }
        
            
    }
}
        

            

    
