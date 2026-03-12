import java.util.HashMap;
import java.util.Map;

/**
 * BookMyStayApp
 *
 * UC4: Room Search & Availability Check
 * Demonstrates read-only access to inventory and filtering available rooms.
 *
 * @version 4.0
 */

abstract class Room {
    int beds;
    int size;
    double price;

    public Room(int beds, int size, double price) {
        this.beds = beds;
        this.size = size;
        this.price = price;
    }

    public void displayDetails(String type) {
        System.out.println(type);
        System.out.println("Beds: " + beds);
        System.out.println("Size: " + size + " sqft");
        System.out.println("Price per night: " + price);
        System.out.println();
    }
}

class SingleRoom extends Room {
    public SingleRoom() {
        super(1, 250, 1500.0);
    }
}

class DoubleRoom extends Room {
    public DoubleRoom() {
        super(2, 400, 2500.0);
    }
}

class SuiteRoom extends Room {
    public SuiteRoom() {
        super(3, 750, 5000.0);
    }
}

/* Inventory holding room availability */
class RoomInventory {

    private HashMap<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single Room", 5);
        inventory.put("Double Room", 3);
        inventory.put("Suite Room", 0);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public Map<String, Integer> getAllAvailability() {
        return inventory;
    }
}

/* Search service performing read-only operations */
class RoomSearchService {

    private RoomInventory inventory;

    public RoomSearchService(RoomInventory inventory) {
        this.inventory = inventory;
    }

    public void searchAvailableRooms() {

        System.out.println("Available Rooms:\n");

        Map<String, Integer> data = inventory.getAllAvailability();

        for (String type : data.keySet()) {

            int available = data.get(type);

            if (available > 0) {

                Room room = null;

                if (type.equals("Single Room"))
                    room = new SingleRoom();
                else if (type.equals("Double Room"))
                    room = new DoubleRoom();
                else if (type.equals("Suite Room"))
                    room = new SuiteRoom();

                if (room != null) {
                    room.displayDetails(type);
                    System.out.println("Available: " + available);
                    System.out.println();
                }
            }
        }
    }
}

public class BookMyStayApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        RoomSearchService searchService = new RoomSearchService(inventory);

        searchService.searchAvailableRooms();
    }
}