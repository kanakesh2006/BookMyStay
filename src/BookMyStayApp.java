import java.util.*;

/**
 * BookMyStayApp
 *
 * UC10: Booking Cancellation & Inventory Rollback
 * Demonstrates safe reversal of booking operations.
 *
 * @version 10.0
 */

/* Reservation record */
class Reservation {

    String reservationId;
    String guestName;
    String roomType;
    String roomId;

    public Reservation(String reservationId, String guestName, String roomType, String roomId) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
        this.roomId = roomId;
    }
}

/* Inventory management */
class InventoryService {

    private Map<String, Integer> inventory = new HashMap<>();

    public InventoryService() {
        inventory.put("Single Room", 4);
        inventory.put("Double Room", 2);
        inventory.put("Suite Room", 1);
    }

    public void increment(String roomType) {
        inventory.put(roomType, inventory.get(roomType) + 1);
    }

    public void displayInventory() {

        System.out.println("\nCurrent Inventory:");

        for (String type : inventory.keySet()) {
            System.out.println(type + " Available: " + inventory.get(type));
        }
    }
}

/* Booking history */
class BookingHistory {

    private Map<String, Reservation> reservations = new HashMap<>();

    public void addReservation(Reservation r) {
        reservations.put(r.reservationId, r);
    }

    public Reservation getReservation(String id) {
        return reservations.get(id);
    }

    public void removeReservation(String id) {
        reservations.remove(id);
    }
}

/* Cancellation service */
class CancellationService {

    private BookingHistory history;
    private InventoryService inventory;
    private Stack<String> rollbackStack = new Stack<>();

    public CancellationService(BookingHistory history, InventoryService inventory) {
        this.history = history;
        this.inventory = inventory;
    }

    public void cancelReservation(String reservationId) {

        Reservation reservation = history.getReservation(reservationId);

        if (reservation == null) {
            System.out.println("Cancellation failed: Reservation does not exist.");
            return;
        }

        rollbackStack.push(reservation.roomId);

        inventory.increment(reservation.roomType);

        history.removeReservation(reservationId);

        System.out.println("Reservation cancelled successfully.");
        System.out.println("Released Room ID: " + rollbackStack.peek());
    }
}

public class BookMyStayApp {

    public static void main(String[] args) {

        InventoryService inventory = new InventoryService();
        BookingHistory history = new BookingHistory();

        Reservation r1 = new Reservation("R101", "Alice", "Single Room", "S1");
        history.addReservation(r1);

        CancellationService cancellationService =
                new CancellationService(history, inventory);

        cancellationService.cancelReservation("R101");

        inventory.displayInventory();
    }
}