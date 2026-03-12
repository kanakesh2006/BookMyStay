import java.util.LinkedList;
import java.util.Queue;

/**
 * BookMyStayApp
 *
 * UC5: Booking Request Intake using Queue (FIFO)
 * Demonstrates fair ordering of booking requests.
 *
 * @version 5.0
 */

/* Reservation represents a guest booking request */
class Reservation {

    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void display() {
        System.out.println("Guest: " + guestName + " | Requested Room: " + roomType);
    }
}

/* Queue managing booking requests */
class BookingRequestQueue {

    private Queue<Reservation> requestQueue = new LinkedList<>();

    /* Add booking request */
    public void addRequest(Reservation reservation) {
        requestQueue.offer(reservation);
        System.out.println("Booking request received for " + reservation.getGuestName());
    }

    /* Display current queue */
    public void displayQueue() {

        System.out.println("\nCurrent Booking Request Queue:\n");

        if (requestQueue.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }

        for (Reservation r : requestQueue) {
            r.display();
        }
    }
}

public class BookMyStayApp {

    public static void main(String[] args) {

        BookingRequestQueue bookingQueue = new BookingRequestQueue();

        /* Guests submit booking requests */
        bookingQueue.addRequest(new Reservation("Alice", "Single Room"));
        bookingQueue.addRequest(new Reservation("Bob", "Double Room"));
        bookingQueue.addRequest(new Reservation("Charlie", "Suite Room"));

        /* Display queued requests */
        bookingQueue.displayQueue();
    }
}