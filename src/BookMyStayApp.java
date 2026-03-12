import java.util.*;

/**
 * BookMyStayApp
 *
 * UC9: Error Handling & Validation
 * Demonstrates input validation and custom exception handling.
 *
 * @version 9.0
 */

/* Custom exception for invalid booking scenarios */
class InvalidBookingException extends Exception {

    public InvalidBookingException(String message) {
        super(message);
    }
}

/* Validator for booking input */
class InvalidBookingValidator {

    private Set<String> validRoomTypes;

    public InvalidBookingValidator() {
        validRoomTypes = new HashSet<>();
        validRoomTypes.add("Single Room");
        validRoomTypes.add("Double Room");
        validRoomTypes.add("Suite Room");
    }

    /* Validate booking input */
    public void validateBooking(String guestName, String roomType, int availableRooms)
            throws InvalidBookingException {

        if (guestName == null || guestName.trim().isEmpty()) {
            throw new InvalidBookingException("Guest name cannot be empty.");
        }

        if (!validRoomTypes.contains(roomType)) {
            throw new InvalidBookingException("Invalid room type selected.");
        }

        if (availableRooms <= 0) {
            throw new InvalidBookingException("No rooms available for the selected type.");
        }
    }
}

public class BookMyStayApp {

    public static void main(String[] args) {

        InvalidBookingValidator validator = new InvalidBookingValidator();

        String guestName = "Alice";
        String roomType = "Deluxe Room";   // intentionally invalid
        int availableRooms = 3;

        try {

            validator.validateBooking(guestName, roomType, availableRooms);

            System.out.println("Booking input is valid. Proceeding with booking...");

        } catch (InvalidBookingException e) {

            System.out.println("Booking failed: " + e.getMessage());
        }

        System.out.println("System continues running safely.");
    }
}