import java.util.*;
import java.io.*;
class Room {
    int number;
    String type;
    double price;
    boolean booked;
    Room(int number, String type, double price) {
        this.number = number;
        this.type = type;
        this.price = price;
        this.booked = false;
    }
}
class Reservation {
    int roomNo;
    String roomType;
    int days;
    double totalBill;
    Reservation(int roomNo, String roomType, int days, double totalBill) {
        this.roomNo = roomNo;
        this.roomType = roomType;
        this.days = days;
        this.totalBill = totalBill;
    }
    public String toString() {
        return roomNo + "," + roomType + "," + days + "," + totalBill;
    }
}
class Customer {
    String name;
    List<Reservation> bookings = new ArrayList<>();
    Customer(String name) {
        this.name = name;
    }
}
class HotelSystem {
    List<Room> rooms = new ArrayList<>();
    Map<String, Customer> customers = new HashMap<>();
    Scanner sc = new Scanner(System.in);
    HotelSystem() {
        createRooms();
        loadBookings();
    }
    void createRooms() {
        for (int i = 1; i <= 5; i++)
            rooms.add(new Room(i, "Standard", 1000));
        for (int i = 6; i <= 10; i++)
            rooms.add(new Room(i, "Deluxe", 2000));
        for (int i = 11; i <= 15; i++)
            rooms.add(new Room(i, "Suite", 4000));
    }
    Customer login() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        customers.putIfAbsent(name, new Customer(name));
        return customers.get(name);
    }
    void showRooms() {
        System.out.println("\nAvailable Rooms:");
        for (Room r : rooms) {
            if (!r.booked)
                System.out.println(r.number + " | " + r.type + " | Rs" + r.price);
        }
    }
    void searchRooms() {
        System.out.print("Enter Type (Standard/Deluxe/Suite): ");
        String type = sc.nextLine();
        boolean found = false;
        for (Room r : rooms) {
            if (!r.booked && r.type.equalsIgnoreCase(type)) {
                System.out.println(r.number + " | " + r.type + " | Rs" + r.price);
                found = true;
            }
        }
        if (!found)
            System.out.println("No rooms found.");
    }
    void bookRoom(Customer c) {
        searchRooms();
        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();
        sc.nextLine();
        Room selected = null;
        for (Room r : rooms) {
            if (r.number == roomNo && !r.booked)
                selected = r;
        }
        if (selected == null) {
            System.out.println("Room not available!");
            return;
        }
        System.out.print("Enter Days: ");
        int days = sc.nextInt();
        sc.nextLine();
        double bill = days * selected.price;
        System.out.println("Total Bill: Rs" + bill);
        System.out.print("Pay (yes/no): ");
        String pay = sc.nextLine();
        if (!pay.equalsIgnoreCase("yes")) {
            System.out.println("Payment Failed!");
            return;
        }
        selected.booked = true;
        Reservation res = new Reservation(selected.number, selected.type, days, bill);
        c.bookings.add(res);
        saveBooking(c.name, res);
        System.out.println("Booking Confirmed!");
        System.out.println(res);
    }
    void cancelBooking(Customer c) {
        if (c.bookings.isEmpty()) {
            System.out.println("No bookings!");
            return;
        }
        for (int i = 0; i < c.bookings.size(); i++)
            System.out.println(i + ". " + c.bookings.get(i));
        System.out.print("Enter index: ");
        int idx = sc.nextInt();
        sc.nextLine();
        if (idx < 0 || idx >= c.bookings.size()) {
            System.out.println("Invalid!");
            return;
        }
        Reservation res = c.bookings.remove(idx);
        for (Room r : rooms) {
            if (r.number == res.roomNo)
                r.booked = false;
        }
        System.out.println("Booking Cancelled!");
    }
    void viewBookings(Customer c) {
        if (c.bookings.isEmpty()) {
            System.out.println("No bookings!");
            return;
        }
        for (Reservation r : c.bookings)
            System.out.println("Room " + r.roomNo + " | " + r.roomType +
                    " | Days: " + r.days + " | Bill: Rs" + r.totalBill);
    }
    void saveBooking(String name, Reservation r) {
        try {
            FileWriter fw = new FileWriter("bookings.txt", true);
            fw.write(name + "," + r.toString() + "\n");
            fw.close();
        } catch (Exception e) {
            System.out.println("File Error");
        }
    }
    void loadBookings() {
        try {
            File file = new File("bookings.txt");
            if (!file.exists()) return;
            Scanner fr = new Scanner(file);
            while (fr.hasNextLine()) {
                String[] data = fr.nextLine().split(",");
                if (data.length == 5) {
                    int roomNo = Integer.parseInt(data[1]);
                    for (Room r : rooms)
                        if (r.number == roomNo)
                            r.booked = true;
                }
            }
            fr.close();
        } catch (Exception e) {
            System.out.println("File Error");
        }
    }
    void menu() {
        Customer c = login();
        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1.Show Rooms");
            System.out.println("2.Search Rooms");
            System.out.println("3.Book Room");
            System.out.println("4.Cancel Booking");
            System.out.println("5.View Bookings");
            System.out.println("6.Exit");
            int ch = sc.nextInt();
            sc.nextLine();
            switch (ch) {
                case 1 -> showRooms();
                case 2 -> searchRooms();
                case 3 -> bookRoom(c);
                case 4 -> cancelBooking(c);
                case 5 -> viewBookings(c);
                case 6 -> {
                    System.out.println("Thank you!");
                    return;
                }
                default -> System.out.println("Invalid Choice!");
            }
        }
    }
}
public class HotelApp {
    public static void main(String[] args) {
        HotelSystem hs = new HotelSystem();
        hs.menu();
    }
}