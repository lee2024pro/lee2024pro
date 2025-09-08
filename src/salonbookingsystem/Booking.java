 package salonbookingsystem;

import java.util.ArrayList;

public class Booking {

    // fields
    private String name;
    private String phoneNumber;
    private Services service;

    // list of all bookings
    private static ArrayList<Booking> allBookings = new ArrayList<>();

    // Constructor
    public Booking(String name, String phoneNumber, Services selectedService) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.service = selectedService;
    }

    // Getter methods for unit testing and access
    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public Services getService() {
        return service;
    }

    // Method to display a single booking
    public void displayBooking() {
        System.out.println("--- Booking Details ---");
        System.out.println("Customer: " + name);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Service: " + service.getServiceDetails());
        System.out.println("------------------------");
    }

    // Method to save booking to static list
    public void saveBooking() {
        allBookings.add(this);
        System.out.println("Booking saved successfully for " + name + "!");
    }

    // Static method to display all bookings from the static list
    public static void displayAllBookings() {
        if (allBookings.isEmpty()) {
            System.out.println("No bookings available.");
        } else {
            System.out.println("\n===== All Bookings =====");
            for (Booking b : allBookings) {
                b.displayBooking();
            }
            System.out.println("========================");
        }
    }

    // Static method to display all bookings from a passed ArrayList of bookings
    public static void displayAllBookings(ArrayList<Booking> bookings) {
        if (bookings == null || bookings.isEmpty()) {
            System.out.println("(no bookings yet)");
            return;
        }
        for (Booking b : bookings) {
            b.displayBooking();
        }
    }

    // Static method to add booking to an array and return new count
    public static int addBooking(Booking[] bookings, int total, Booking newBooking) {
        if (total < bookings.length) {
            bookings[total] = newBooking;
            return total + 1;
        } else {
            System.out.println("Booking list is full!");
            return total;
        }
    }

    // Static method to display bookings from an array
    public static void displayAllBookings(Booking[] bookings, int count) {
        for (int i = 0; i < count; i++) {
            bookings[i].displayBooking();
        }
    }

    // Getter for allBookings array list (for testing access)
    public static ArrayList<Booking> getAllBookings() {
        return allBookings;
    }
}
