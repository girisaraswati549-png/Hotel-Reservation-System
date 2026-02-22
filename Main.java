import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        hotel.addRoom(new Room(101, "Single", 2000));
        hotel.addRoom(new Room(102, "Double", 3500));

        System.out.println("Welcome to the Hotel Reservation System!");

        Customer customer = new Customer(1, "Saraswati", "9800000000");
        Booking booking = new Booking(1, customer);

        System.out.println("Available Rooms:");
        for (Room room : hotel.getRooms()) {
            System.out.println(room.getDetails());
        }

        System.out.println("Select room number to book: ");
        int roomNum = sc.nextInt();
        for (Room room : hotel.getRooms()) {
            if (roomNum == roomNum) booking.addRoom(room);
        }

        hotel.makeBooking(booking);

        System.out.println("Booking successful! Total amount: Rs." + booking.calculateTotal());
        sc.close();
    }
}
