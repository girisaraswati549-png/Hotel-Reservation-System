import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.GridLayout;
import java.io.*;
import java.util.*;

// ================= ABSTRACT CLASS =================
abstract class Room implements Serializable {
    private String id;
    private String name;
    private String category;
    private double pricePerNight;

    public Room(String id, String name, double pricePerNight, String category) {
        this.id = id;
        this.name = name;
        this.pricePerNight = pricePerNight;
        this.category = category;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPricePerNight() { return pricePerNight; }
    public String getCategory() { return category; }

    public void setPricePerNight(double pricePerNight) { this.pricePerNight = pricePerNight; }
}

// ================= ROOM TYPES =================
class SingleRoom extends Room { public SingleRoom(String id, String name, double price) { super(id, name, price, "Single"); } }
class DoubleRoom extends Room { public DoubleRoom(String id, String name, double price) { super(id, name, price, "Double"); } }
class DeluxeRoom extends Room { public DeluxeRoom(String id, String name, double price) { super(id, name, price, "Deluxe"); } }
class SuiteRoom extends Room { public SuiteRoom(String id, String name, double price) { super(id, name, price, "Suite"); } }

// ================= CUSTOMER =================
class Guest implements Serializable {
    private String name;
    private String phone;
    public Guest(String name, String phone) { this.name = name; this.phone = phone; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
}

// ================= BOOKING CART =================
class BookingCart implements Serializable {
    private Map<Room, Integer> bookings = new LinkedHashMap<>();

    public void addRoom(Room r, int nights) { bookings.put(r, bookings.getOrDefault(r,0)+nights); }

    public void removeRoom(String name) {
        for(Room r : new ArrayList<>(bookings.keySet())) {
            if(r.getName().equalsIgnoreCase(name)) { bookings.remove(r); JOptionPane.showMessageDialog(null,name+" removed!"); return; }
        }
        JOptionPane.showMessageDialog(null,"Room not found!");
    }

    public void updateNights(String name, int nights) {
        for(Room r : bookings.keySet()) {
            if(r.getName().equalsIgnoreCase(name)) {
                if(nights<=0) bookings.remove(r); else bookings.put(r, nights);
                JOptionPane.showMessageDialog(null,"Nights updated!");
                return;
            }
        }
        JOptionPane.showMessageDialog(null,"Room not found!");
    }

    public Map<Room,Integer> getBookings() { return bookings; }
    public void clearCart() { bookings.clear(); }
    public boolean isEmpty() { return bookings.isEmpty(); }

    public double calculateSubtotal() {
        double sum=0;
        for(Map.Entry<Room,Integer> e: bookings.entrySet()) sum+=e.getKey().getPricePerNight()*e.getValue();
        return sum;
    }
}

// ================= BOOKING PROCESSOR =================
class BookingProcessor extends Thread {
    private int bookingId;
    public BookingProcessor(int bookingId) { this.bookingId=bookingId; }
    public void run() {
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        JOptionPane.showMessageDialog(null,"Booking #"+bookingId+" Confirmed Successfully!");
    }
}

// ================= MAIN SYSTEM =================
public class HotelReservationSystem {
    private BookingCart cart = new BookingCart();
    private java.util.List<Room> rooms = new ArrayList<>();
    private java.util.List<String> bookingHistory = new ArrayList<>();
    private int bookingCounter = 1;

    public static void main(String[] args) { SwingUtilities.invokeLater(() -> new HotelReservationSystem().createGUI()); }

    public HotelReservationSystem() { initializeRooms(); }

    private void createGUI() {
        JFrame frame = new JFrame("Hotel Reservation System");
        frame.setSize(700,700);
        frame.setLayout(new GridLayout(10,1,10,10));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton singleBtn = new JButton("Single Rooms");
        JButton doubleBtn = new JButton("Double Rooms");
        JButton deluxeBtn = new JButton("Deluxe Rooms");
        JButton suiteBtn = new JButton("Suite Rooms");
        JButton viewCartBtn = new JButton("View Booking Cart");
        JButton removeBtn = new JButton("Remove Room");
        JButton updateBtn = new JButton("Update Nights");
        JButton checkoutBtn = new JButton("Checkout");
        JButton searchBtn = new JButton("Search Room");
        JButton adminBtn = new JButton("Admin Panel");

        singleBtn.addActionListener(e -> displayRooms("Single"));
        doubleBtn.addActionListener(e -> displayRooms("Double"));
        deluxeBtn.addActionListener(e -> displayRooms("Deluxe"));
        suiteBtn.addActionListener(e -> displayRooms("Suite"));
        viewCartBtn.addActionListener(e -> displayCart());
        removeBtn.addActionListener(e -> removeFromCart());
        updateBtn.addActionListener(e -> updateNights());
        checkoutBtn.addActionListener(e -> checkout());
        searchBtn.addActionListener(e -> searchRoom());
        adminBtn.addActionListener(e -> adminPanel());

        frame.add(singleBtn); frame.add(doubleBtn); frame.add(deluxeBtn); frame.add(suiteBtn);
        frame.add(viewCartBtn); frame.add(removeBtn); frame.add(updateBtn); frame.add(checkoutBtn);
        frame.add(searchBtn); frame.add(adminBtn);

        frame.setVisible(true);
    }

    private void initializeRooms() {
        // ================= SINGLE ROOMS =================
        rooms.add(new SingleRoom("S1","Single Room A",3000));
        rooms.add(new SingleRoom("S2","Single Room B",3200));
        rooms.add(new SingleRoom("S3","Single Room C",3500));
        rooms.add(new SingleRoom("S4","Single Room D",2800));
        rooms.add(new SingleRoom("S5","Single Room E",3300));
        rooms.add(new SingleRoom("S6","Single Room F",3100));
        rooms.add(new SingleRoom("S7","Single Room G",2900));
        rooms.add(new SingleRoom("S8","Single Room H",3000));
        rooms.add(new SingleRoom("S9","Single Room I",3400));
        rooms.add(new SingleRoom("S10","Single Room J",3600));

        // ================= DOUBLE ROOMS =================
        rooms.add(new DoubleRoom("D1","Double Room A",5000));
        rooms.add(new DoubleRoom("D2","Double Room B",5200));
        rooms.add(new DoubleRoom("D3","Double Room C",5500));
        rooms.add(new DoubleRoom("D4","Double Room D",4800));
        rooms.add(new DoubleRoom("D5","Double Room E",5300));
        rooms.add(new DoubleRoom("D6","Double Room F",5100));
        rooms.add(new DoubleRoom("D7","Double Room G",4900));
        rooms.add(new DoubleRoom("D8","Double Room H",5000));
        rooms.add(new DoubleRoom("D9","Double Room I",5400));
        rooms.add(new DoubleRoom("D10","Double Room J",5600));

        // ================= DELUXE ROOMS =================
        rooms.add(new DeluxeRoom("DL1","Deluxe Room A",7000));
        rooms.add(new DeluxeRoom("DL2","Deluxe Room B",7200));
        rooms.add(new DeluxeRoom("DL3","Deluxe Room C",7500));
        rooms.add(new DeluxeRoom("DL4","Deluxe Room D",6800));
        rooms.add(new DeluxeRoom("DL5","Deluxe Room E",7300));
        rooms.add(new DeluxeRoom("DL6","Deluxe Room F",7100));
        rooms.add(new DeluxeRoom("DL7","Deluxe Room G",6900));
        rooms.add(new DeluxeRoom("DL8","Deluxe Room H",7000));
        rooms.add(new DeluxeRoom("DL9","Deluxe Room I",7400));
        rooms.add(new DeluxeRoom("DL10","Deluxe Room J",7600));

        // ================= SUITE ROOMS =================
        rooms.add(new SuiteRoom("SU1","Suite Room A",10000));
        rooms.add(new SuiteRoom("SU2","Suite Room B",10200));
        rooms.add(new SuiteRoom("SU3","Suite Room C",10500));
        rooms.add(new SuiteRoom("SU4","Suite Room D",9800));
        rooms.add(new SuiteRoom("SU5","Suite Room E",10300));
        rooms.add(new SuiteRoom("SU6","Suite Room F",10100));
        rooms.add(new SuiteRoom("SU7","Suite Room G",9900));
        rooms.add(new SuiteRoom("SU8","Suite Room H",10000));
        rooms.add(new SuiteRoom("SU9","Suite Room I",10400));
        rooms.add(new SuiteRoom("SU10","Suite Room J",10600));
    }

    private void displayRooms(String category) {
        StringBuilder sb = new StringBuilder(category + " Rooms:\n");
        for(Room r: rooms) if(r.getCategory().equalsIgnoreCase(category))
            sb.append(r.getId()).append(" | ").append(r.getName()).append(" | Rs ").append(r.getPricePerNight()).append("\n");

        String id = JOptionPane.showInputDialog(sb + "\nEnter Room ID (leave empty to cancel):");
        if(id==null || id.trim().isEmpty()) return;

        Room selected = null;
        for(Room r: rooms) if(r.getId().equalsIgnoreCase(id)) { selected=r; break; }
        if(selected==null) { JOptionPane.showMessageDialog(null,"Invalid Room ID!"); return; }

        try {
            int nights = Integer.parseInt(JOptionPane.showInputDialog("Enter Number of Nights:"));
            if(nights<=0) throw new Exception();
            cart.addRoom(selected, nights);
            JOptionPane.showMessageDialog(null,"Added to booking cart!");
        } catch(Exception e) { JOptionPane.showMessageDialog(null,"Invalid number of nights!"); }
    }

    private void displayCart() {
        if(cart.isEmpty()) { JOptionPane.showMessageDialog(null,"Booking Cart Empty!"); return; }
        String[] cols = {"Room","Nights","Price/Night","Total"};
        DefaultTableModel model = new DefaultTableModel(cols,0);
        for(Map.Entry<Room,Integer> e: cart.getBookings().entrySet())
            model.addRow(new Object[]{e.getKey().getName(),e.getValue(),e.getKey().getPricePerNight(),e.getValue()*e.getKey().getPricePerNight()});

        JTable table = new JTable(model);
        table.setEnabled(false); table.setRowHeight(25);
        DefaultTableCellRenderer right = new DefaultTableCellRenderer();
        right.setHorizontalAlignment(SwingConstants.RIGHT);
        table.getColumnModel().getColumn(2).setCellRenderer(right);
        table.getColumnModel().getColumn(3).setCellRenderer(right);

        JOptionPane.showMessageDialog(null,new JScrollPane(table),"Booking Cart",JOptionPane.INFORMATION_MESSAGE);
    }

    private void removeFromCart() {
        if(cart.isEmpty()) { JOptionPane.showMessageDialog(null,"Booking Cart Empty!"); return; }
        String room = JOptionPane.showInputDialog("Enter room name to remove:");
        if(room!=null) cart.removeRoom(room.trim());
    }

    private void updateNights() {
        if(cart.isEmpty()) { JOptionPane.showMessageDialog(null,"Booking Cart Empty!"); return; }
        String room = JOptionPane.showInputDialog("Enter room name to update:");
        if(room!=null) {
            try {
                int nights = Integer.parseInt(JOptionPane.showInputDialog("Enter new number of nights:"));
                cart.updateNights(room.trim(),nights);
            } catch(Exception e) { JOptionPane.showMessageDialog(null,"Invalid number!"); }
        }
    }

    private void searchRoom() {
        String keyword = JOptionPane.showInputDialog("Enter room name to search:");
        if(keyword==null || keyword.trim().isEmpty()) return;
        StringBuilder sb = new StringBuilder("Search Results:\n");
        boolean found=false;
        for(Room r: rooms)
            if(r.getName().toLowerCase().contains(keyword.toLowerCase())) {
                sb.append(r.getId()).append(" | ").append(r.getName()).append(" | Rs ").append(r.getPricePerNight()).append("\n");
                found=true;
            }
        if(!found) sb.append("No rooms found!");
        JOptionPane.showMessageDialog(null,sb.toString());
    }

    private void checkout() {
        if(cart.isEmpty()) { JOptionPane.showMessageDialog(null,"Booking Cart Empty!"); return; }

        String name;
        while(true) { name = JOptionPane.showInputDialog("Full Name:"); if(name!=null && !name.trim().isEmpty()) break; JOptionPane.showMessageDialog(null,"Name required!"); }
        String phone;
        while(true) { phone = JOptionPane.showInputDialog("Enter 10-digit phone (98/97):"); if(phone!=null && phone.matches("^(98|97)\\d{8}$")) break; JOptionPane.showMessageDialog(null,"Invalid phone!"); }

        Guest guest = new Guest(name,phone);
        double subtotal = cart.calculateSubtotal();
        double serviceFee = subtotal>50000?0:500;
        double total = subtotal+serviceFee;

        // ==== Bill Table ====
        String[] cols = {"Room","Nights","Price/Night","Total"};
        DefaultTableModel model = new DefaultTableModel(cols,0);
        for(Map.Entry<Room,Integer> e: cart.getBookings().entrySet())
            model.addRow(new Object[]{e.getKey().getName(),e.getValue(),e.getKey().getPricePerNight(),e.getValue()*e.getKey().getPricePerNight()});
        model.addRow(new Object[]{"","","Subtotal",subtotal});
        model.addRow(new Object[]{"","","Service Fee",serviceFee});
        model.addRow(new Object[]{"","","Total",total});

        JTable table = new JTable(model);
        table.setEnabled(false); table.setRowHeight(25);
        DefaultTableCellRenderer right = new DefaultTableCellRenderer();
        right.setHorizontalAlignment(SwingConstants.RIGHT);
        table.getColumnModel().getColumn(2).setCellRenderer(right);
        table.getColumnModel().getColumn(3).setCellRenderer(right);

        JOptionPane.showMessageDialog(null,new JScrollPane(table),"Final Booking Bill",JOptionPane.INFORMATION_MESSAGE);

        // Save to file
        try(PrintWriter pw = new PrintWriter(new FileWriter("booking_receipt.txt",true))){
            pw.println("Guest: "+guest.getName()+" | Phone: "+guest.getPhone());
            for(Map.Entry<Room,Integer> e: cart.getBookings().entrySet())
                pw.println(e.getKey().getName()+" x"+e.getValue()+" nights = Rs "+(e.getKey().getPricePerNight()*e.getValue()));
            pw.println("Subtotal: Rs "+subtotal);
            pw.println("Service Fee: Rs "+serviceFee);
            pw.println("Total: Rs "+total);
            pw.println("--------------------------------------");
        } catch(Exception ex){ ex.printStackTrace(); }

        bookingHistory.add("Booking#"+bookingCounter+": Rs "+total);
        new BookingProcessor(bookingCounter++).start();
        cart.clearCart();
    }

    private void adminPanel() {
        String pass = JOptionPane.showInputDialog("Enter admin password:");
        if(!"admin123".equals(pass)) { JOptionPane.showMessageDialog(null,"Access Denied!"); return; }

        String[] options = {"Add Room","Remove Room","Change Price","View Bookings","Cancel"};
        int choice = JOptionPane.showOptionDialog(null,"Admin Panel","Admin",0,JOptionPane.INFORMATION_MESSAGE,null,options,options[0]);
        if(choice==0) addNewRoom();
        else if(choice==1) removeRoomAdmin();
        else if(choice==2) changePriceAdmin();
        else if(choice==3) viewBookings();
    }

    private void addNewRoom() {
        String cat = JOptionPane.showInputDialog("Enter Category (Single/Double/Deluxe/Suite):");
        String id = JOptionPane.showInputDialog("Enter ID:");
        String name = JOptionPane.showInputDialog("Enter Name:");
        double price = Double.parseDouble(JOptionPane.showInputDialog("Enter Price per Night:"));

        Room r=null;
        switch(cat.toLowerCase()) {
            case "single": r=new SingleRoom(id,name,price); break;
            case "double": r=new DoubleRoom(id,name,price); break;
            case "deluxe": r=new DeluxeRoom(id,name,price); break;
            case "suite": r=new SuiteRoom(id,name,price); break;
            default: JOptionPane.showMessageDialog(null,"Invalid Category!"); return;
        }
        rooms.add(r);
        JOptionPane.showMessageDialog(null,"Room Added!");
    }

    private void removeRoomAdmin() {
        String id = JOptionPane.showInputDialog("Enter Room ID to remove:");
        for(Room r: new ArrayList<>(rooms)) {
            if(r.getId().equalsIgnoreCase(id)) { rooms.remove(r); JOptionPane.showMessageDialog(null,"Room Removed!"); return; }
        }
        JOptionPane.showMessageDialog(null,"Room not found!");
    }

    private void changePriceAdmin() {
        String id = JOptionPane.showInputDialog("Enter Room ID to change price:");
        for(Room r: rooms) {
            if(r.getId().equalsIgnoreCase(id)) {
                double price = Double.parseDouble(JOptionPane.showInputDialog("Enter new price per night:"));
                r.setPricePerNight(price);
                JOptionPane.showMessageDialog(null,"Price Updated!");
                return;
            }
        }
        JOptionPane.showMessageDialog(null,"Room not found!");
    }

    private void viewBookings() {
        if(bookingHistory.isEmpty()) { JOptionPane.showMessageDialog(null,"No bookings yet."); return; }
        StringBuilder sb = new StringBuilder("Booking History:\n");
        for(String b: bookingHistory) sb.append(b).append("\n");
        JOptionPane.showMessageDialog(null,sb.toString());
    }
}