import java.io.*;
import java.util.*;

/**
 * BookMyStayApp
 *
 * UC12: Data Persistence & System Recovery
 * Demonstrates saving and restoring system state using serialization.
 *
 * @version 12.0
 */

/* Reservation record */
class Reservation implements Serializable {

    private static final long serialVersionUID = 1L;

    String reservationId;
    String guestName;
    String roomType;

    public Reservation(String reservationId, String guestName, String roomType) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

/* System state container */
class SystemState implements Serializable {

    private static final long serialVersionUID = 1L;

    Map<String, Integer> inventory;
    List<Reservation> bookingHistory;

    public SystemState(Map<String, Integer> inventory, List<Reservation> bookingHistory) {
        this.inventory = inventory;
        this.bookingHistory = bookingHistory;
    }
}

/* Persistence service */
class PersistenceService {

    private static final String FILE_NAME = "system_state.dat";

    /* Save system state */
    public void saveState(SystemState state) {

        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            out.writeObject(state);
            System.out.println("System state saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving system state.");
        }
    }

    /* Load system state */
    public SystemState loadState() {

        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            System.out.println("System state restored successfully.");
            return (SystemState) in.readObject();

        } catch (Exception e) {

            System.out.println("No valid persistence file found. Starting fresh.");

            Map<String, Integer> inventory = new HashMap<>();
            inventory.put("Single Room", 5);
            inventory.put("Double Room", 3);
            inventory.put("Suite Room", 2);

            return new SystemState(inventory, new ArrayList<>());
        }
    }
}

public class BookMyStayApp {

    public static void main(String[] args) {

        PersistenceService persistence = new PersistenceService();

        /* Load previous system state */
        SystemState state = persistence.loadState();

        /* Display recovered inventory */
        System.out.println("\nRecovered Inventory:");

        for (String type : state.inventory.keySet()) {
            System.out.println(type + " Available: " + state.inventory.get(type));
        }

        /* Simulate new booking */
        Reservation newBooking = new Reservation("R101", "Alice", "Single Room");
        state.bookingHistory.add(newBooking);
        state.inventory.put("Single Room", state.inventory.get("Single Room") - 1);

        System.out.println("\nNew booking added.");

        /* Save updated state before shutdown */
        persistence.saveState(state);
    }
}