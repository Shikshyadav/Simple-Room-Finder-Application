package models;

public class Room {
    private int roomNo;
    private String location;
    private double price;
    private boolean isBooked;
    private String bookedBy;

    public Room(int roomNo, String location, double price) {
        this.roomNo = roomNo;
        this.location = location;
        this.price = price;
        this.isBooked = false;
        this.bookedBy = "";
    }

    public int getRoomNo() { return roomNo; }
    public String getLocation() { return location; }
    public double getPrice() { return price; }
    public boolean isBooked() { return isBooked; }
    public String getBookedBy() { return bookedBy; }

    public void bookRoom(String customerEmail) {
        this.isBooked = true;
        this.bookedBy = customerEmail;
    }

    public void setBooked(boolean booked) {
        this.isBooked = booked;
    }

    @Override
    public String toString() {
        String status = isBooked ? "Booked by: " + bookedBy : "Available";
        return "Room No: " + roomNo + ", Location: " + location + ", Price: " + price + ", Status: " + status;
    }

    public String toFileString() {
        return roomNo + "," + location + "," + price + "," + isBooked + "," + bookedBy;
    }

    public static Room fromFileString(String line) {
        String[] p = line.split(",");
        Room r = new Room(Integer.parseInt(p[0]), p[1], Double.parseDouble(p[2]));
        r.setBooked(Boolean.parseBoolean(p[3]));
        if (p.length > 4) r.bookRoom(p[4]);
        return r;
    }
}
