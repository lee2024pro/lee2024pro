package bookingsUnitTesting;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import salonbookingsystem.Booking;
import salonbookingsystem.Services;

/**
 *
 * @author Lerato
 */
class salonbookingsystem {
    // implementation of Services for testing
    private static class StubService extends Services {
        private String details;
        
        public StubService(String detail) {
            super();
            this.details = details;
        }
        @Override
        public String getServiceDetails() {
            return details;
        }
    }

    private Booking booking1;
    private StubService testService;

    @BeforeEach
    public void setup() {
        testService = new StubService("Test Service");
        booking1 = new Booking("John ", "1234567890", testService);

        // Clear static bookings list before each test
        Booking.getAllBookings().clear();
    }
//test method to test the constructor
    @Test
    public void testConstructorAndGetters() {
        assertEquals("Lee", booking1.getName());
        assertEquals("1234567890", booking1.getPhoneNumber());
        assertEquals("Test Service", booking1.getService().getServiceDetails());
    }
// test method to check if bookings are saved
    @Test
    public void testSaveBooking() {
        booking1.saveBooking();
        ArrayList<Booking> allBookings = Booking.getAllBookings();
        assertEquals(1, allBookings.size());
        assertSame(booking1, allBookings.get(0));
    }

    @Test
    public void testDisplayAllBookings_emptyList() {
       
        
        Booking.displayAllBookings();
    }

    @Test
    public void testDisplayAllBookings_withList() {
        booking1.saveBooking();
        // This calls the static no-arg version that uses internal list
        Booking.displayAllBookings();
    }

    @Test
    public void testAddBookingArray() {
        Booking[] bookingsArray = new Booking[2];
        int total = 0;

        total = Booking.addBooking(bookingsArray, total, booking1);
        assertEquals(1, total);
        assertEquals(booking1, bookingsArray[0]);

        Booking booking2 = new Booking("Nkanyezi", "0987654321", testService);
        total = Booking.addBooking(bookingsArray, total, booking2);
        assertEquals(2, total);
        assertEquals(booking2, bookingsArray[1]);

        // Attempt to add when full
        Booking booking3 = new Booking("Third", "111222333", testService);
        int newTotal = Booking.addBooking(bookingsArray, total, booking3);
        assertEquals(2, newTotal, "Booking list should be full, no increment in total");
    }
}

