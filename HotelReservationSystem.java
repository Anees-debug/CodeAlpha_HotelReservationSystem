import java.util.*;
import java.io.*;
class Room {
    int roomNumber;
    String category;
    double price;
    boolean available;

    Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.available = true;
    }

    void displayRoom() {
        System.out.println(roomNumber + " | " + category +
                " | Rs." + price + " | " +
                (available ? "Available" : "Booked"));
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void saveBooking(String details) {
        try (FileWriter fw = new FileWriter("bookings.txt", true)) {
            fw.write(details + System.lineSeparator());
        } catch (IOException e) {
            System.out.println("Unable to save booking.");
        }
    }

    static void viewRooms() {
        System.out.println("\n----- AVAILABLE HOTEL ROOMS -----");
        for (Room room : rooms) {
            room.displayRoom();
        }
    }

    static void bookRoom() {
        viewRooms();

        System.out.print("\nEnter room number to book: ");
        int number = sc.nextInt();
        sc.nextLine();

        Room selected = null;

        for (Room room : rooms) {
            if (room.roomNumber == number && room.available) {
                selected = room;
                break;
            }
        }

        if (selected == null) {
            System.out.println("Room not available!");
            return;
        }

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        System.out.println("Room Price: Rs." + selected.price);
        System.out.print("Confirm payment? (yes/no): ");
        String payment = sc.nextLine();

        if (payment.equalsIgnoreCase("yes")) {
            selected.available = false;

            String details = "Customer: " + name +
                    ", Room: " + selected.roomNumber +
                    ", Category: " + selected.category +
                    ", Amount: Rs." + selected.price;

            saveBooking(details);

            System.out.println("Payment successful!");
            System.out.println("Room booked successfully!");
            System.out.println(details);

        } else {
            System.out.println("Booking cancelled.");
        }
    }

    static void cancelBooking() {
        System.out.print("Enter room number to cancel: ");
        int number = sc.nextInt();

        for (Room room : rooms) {
            if (room.roomNumber == number && !room.available) {
                room.available = true;
                System.out.println("Reservation cancelled successfully!");
                System.out.println("Note: This demo does not process refunds.");
                return;
            }
        }

        System.out.println("No booking found for this room.");
    }

    static void viewBookings() {
        System.out.println("\n----- BOOKING DETAILS -----");

        try (BufferedReader br = new BufferedReader(
                new FileReader("bookings.txt"))) {

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("No saved booking details found.");
        }
    }

    public static void main(String[] args) {

        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Deluxe", 2500));
        rooms.add(new Room(103, "Suite", 4000));

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    cancelBooking();
                    break;

                case 4:
                    viewBookings();
                    break;

                case 5:
                    System.out.println("Thank you for visiting!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}