import java.util.*;

/**
 * BookMyStayApp
 *
 * UC7: Add-On Service Selection
 * Demonstrates attaching optional services to a reservation.
 *
 * @version 7.0
 */

/* Represents an optional add-on service */
class Service {

    private String name;
    private double price;

    public Service(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }
}

/* Manages add-on services linked to reservations */
class AddOnServiceManager {

    private Map<String, List<Service>> reservationServices = new HashMap<>();

    /* Add service to reservation */
    public void addService(String reservationId, Service service) {

        reservationServices.putIfAbsent(reservationId, new ArrayList<>());
        reservationServices.get(reservationId).add(service);

        System.out.println("Service added: " + service.getName() +
                " for Reservation ID: " + reservationId);
    }

    /* Display services for reservation */
    public void displayServices(String reservationId) {

        List<Service> services = reservationServices.get(reservationId);

        if (services == null || services.isEmpty()) {
            System.out.println("No add-on services selected.");
            return;
        }

        System.out.println("\nSelected Services for Reservation " + reservationId + ":");

        for (Service s : services) {
            System.out.println("- " + s.getName() + " : " + s.getPrice());
        }
    }

    /* Calculate total add-on cost */
    public double calculateTotalCost(String reservationId) {

        List<Service> services = reservationServices.get(reservationId);

        if (services == null) return 0;

        double total = 0;

        for (Service s : services) {
            total += s.getPrice();
        }

        return total;
    }
}

public class BookMyStayApp {

    public static void main(String[] args) {

        AddOnServiceManager manager = new AddOnServiceManager();

        String reservationId = "R101";

        /* Guest selects services */
        manager.addService(reservationId, new Service("Breakfast", 300));
        manager.addService(reservationId, new Service("Airport Pickup", 800));
        manager.addService(reservationId, new Service("Spa Access", 1200));

        /* Display selected services */
        manager.displayServices(reservationId);

        /* Calculate additional cost */
        double total = manager.calculateTotalCost(reservationId);

        System.out.println("\nTotal Add-On Cost: " + total);
    }
}