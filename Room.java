public class Room {
    private int roomNumber;
    private String type;
    private double price;
    private boolean isAvailable;

    public Room(int roomNumber, String type, double price) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
        this.isAvailable = true;
    }

    public boolean isAvailable() { return isAvailable; }
    public void book() { isAvailable = false; }
    public void cancel() { isAvailable = true; }
    public String getDetails() {
        return "Room " + roomNumber + ": " + type + " - Rs." + price;
    }
}
