import java.util.*;

/**
 * BookMyStayApp
 *
 * UC8: Booking History & Reporting
 * Stores confirmed bookings and generates reports.
 *
 * @version 8.0
 */

/* Reservation record */
class Reservation {

    private String reservationId;
    private String guestName;
    private String roomType;

    public Reservation(String reservationId, String guestName, String roomType) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void display() {
        System.out.println("Reservation ID: " + reservationId +
                " | Guest: " + guestName +
                " | Room Type: " + roomType);
    }
}

/* Stores booking history */
class BookingHistory {

    private List<Reservation> history = new ArrayList<>();

    /* Add confirmed booking */
    public void addReservation(Reservation reservation) {
        history.add(reservation);
    }

    /* Retrieve booking history */
    public List<Reservation> getAllReservations() {
        return history;
    }
}

/* Generates reports */
class BookingReportService {

    private BookingHistory bookingHistory;

    public BookingReportService(BookingHistory bookingHistory) {
        this.bookingHistory = bookingHistory;
    }

    /* Display booking history */
    public void showAllBookings() {

        System.out.println("\nBooking History:\n");

        List<Reservation> reservations = bookingHistory.getAllReservations();

        if (reservations.isEmpty()) {
            System.out.println("No bookings recorded.");
            return;
        }

        for (Reservation r : reservations) {
            r.display();
        }
    }

    /* Generate summary report */
    public void generateSummaryReport() {

        Map<String, Integer> roomTypeCount = new HashMap<>();

        for (Reservation r : bookingHistory.getAllReservations()) {
            roomTypeCount.put(
                    r.getRoomType(),
                    roomTypeCount.getOrDefault(r.getRoomType(), 0) + 1
            );
        }

        System.out.println("\nBooking Summary Report:\n");

        for (String type : roomTypeCount.keySet()) {
            System.out.println(type + " Bookings: " + roomTypeCount.get(type));
        }
    }
}

public class BookMyStayApp {

    public static void main(String[] args) {

        BookingHistory history = new BookingHistory();
        BookingReportService reportService = new BookingReportService(history);

        /* Simulated confirmed bookings */
        history.addReservation(new Reservation("R101", "Alice", "Single Room"));
        history.addReservation(new Reservation("R102", "Bob", "Double Room"));
        history.addReservation(new Reservation("R103", "Charlie", "Single Room"));

        /* Admin views booking history */
        reportService.showAllBookings();

        /* Admin generates summary report */
        reportService.generateSummaryReport();
    }
}