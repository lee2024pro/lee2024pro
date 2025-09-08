package salonbookingsystem;
/*
This program demonstrates basic Java programming concepts of inheritance,extending classes,overrinding
// including methods and arrays, as discussed by Farrell
* Author : Joyce Ferrell
* Title : Java Programming
* Edition : Tenth Edition
* Publisher :Cengage
* year : 2024
Chapter : 9 (pg 329- 345) 
*/
import java.util.Scanner;
import java.util.ArrayList;

public class SalonBookingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Booking> bookings = new ArrayList<>();

        // Creating available services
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
            System.out.println("5. Book a Facial (Luxury)");
            System.out.println("6. Book a Facial (Deep Cleansing)");
            System.out.println("7. Show All Bookings");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); //  newline

            Services selectedService = null;
// switch case for choices of services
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
                    continue; // displaying all bookings at once 
                case 8:
                    System.out.println("Goodbye!");
                    running = false;
                    continue;
                default:
                    System.out.println("Invalid choice. Try again.");
                    continue;
            }

            // Booking flow (only for choices 1-6)
            System.out.print("Enter your name: ");
            String name = sc.nextLine();
            System.out.print("Enter your phone number: ");
            String phone = sc.nextLine();

            Booking newBooking = new Booking(name, phone, selectedService);
            bookings.add(newBooking);
            System.out.println("Booking confirmed for " + name + " (" + selectedService.getServiceDetails() + ")");
        }

        sc.close();
    }
}
