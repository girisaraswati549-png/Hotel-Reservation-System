import java.util.ArrayList;

public class Hotel {
    private ArrayList<Room> rooms;
    private ArrayList<Booking> bookings;

    public Hotel() {
        rooms = new ArrayList<>();
        bookings = new ArrayList<>();
    }

    public void addRoom(Room room) { rooms.add(room); }
    public ArrayList<Room> getRooms() { return rooms; }

    public void makeBooking(Booking booking) { bookings.add(booking); }
}
