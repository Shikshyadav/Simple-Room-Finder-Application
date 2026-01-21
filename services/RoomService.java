package services;

import models.Room;
import utils.InputValidator;
import java.io.*;
import java.util.*;

public class RoomService {
    private List<Room> rooms;
    private final String filePath = "data/rooms.txt";
    private Scanner sc = new Scanner(System.in);

    public RoomService() {
        rooms = loadRoomsFromFile();
        loadDefaultRooms();
    }

    private void loadDefaultRooms() {
        if (rooms.size() == 0) {
            rooms.add(new Room(101, "Bhaktapur - Suryabinayak", 6000));
            rooms.add(new Room(102, "Bhaktapur - Chyamasingh", 5500));
            rooms.add(new Room(103, "Bhaktapur - Gatthaghar", 5000));
            saveRoomsToFile();
        }
    }

    public void addRooms() {
    System.out.print("How many rooms do you want to add? ");
    int count = Integer.parseInt(sc.nextLine());
    for (int i = 0; i < count; i++) {
        System.out.println("\nAdding room " + (i + 1));
        int roomNo = InputValidator.inputRoomNumber();
        System.out.print("Enter location: ");   // Any text allowed
        String loc = sc.nextLine();
        double price = InputValidator.inputPrice();
        rooms.add(new Room(roomNo, loc, price));
    }
    saveRoomsToFile();
    System.out.println("Rooms added successfully!");
}


    public void viewAllRooms() {
        if (rooms.size() == 0) {
            System.out.println("No rooms available.");
            return;
        }
        for (Room r : rooms) System.out.println(r);
    }

    public void viewAvailableRooms() {
        boolean found = false;
        for (Room r : rooms) {
            if (!r.isBooked()) {
                found = true;
                System.out.println(r);
            }
        }
        if (!found) System.out.println("No rooms available at the moment.");
    }

    public void viewBookedRooms() {
        boolean found = false;
        for (Room r : rooms) {
            if (r.isBooked()) {
                found = true;
                System.out.println(r);
            }
        }
        if (!found) System.out.println("No rooms are booked yet.");
    }

    public void bookRoom(int roomNo, String customerEmail) {
        for (Room r : rooms) {
            if (r.getRoomNo() == roomNo) {
                if (!r.isBooked()) {
                    r.bookRoom(customerEmail);
                    saveRoomsToFile();
                    System.out.println("Room booked successfully!");
                    return;
                } else {
                    System.out.println("Room already booked!");
                    return;
                }
            }
        }
        System.out.println("Room not found.");
    }

    private List<Room> loadRoomsFromFile() {
        List<Room> list = new ArrayList<>();
        File f = new File(filePath);
        if (!f.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) list.add(Room.fromFileString(line));
        } catch (Exception e) {
            System.out.println("Error loading rooms.");
        }
        return list;
    }

    private void saveRoomsToFile() {
        try {
            File f = new File(filePath);
            f.getParentFile().mkdirs(); // create folder if not exists
            PrintWriter pw = new PrintWriter(new FileWriter(f));
            for (Room r : rooms) pw.println(r.toFileString());
            pw.close();
        } catch (Exception e) {
            System.out.println("Error saving rooms.");
        }
    }

    public List<Room> getRooms() { return rooms; }

    public void deleteRoom() {
    if (rooms.size() == 0) {
        System.out.println("No rooms available to delete.");
        return;
    }

    int roomNo = InputValidator.inputRoomNumber();
    Room toDelete = null;

    for (Room r : rooms) {
        if (r.getRoomNo() == roomNo) {
            toDelete = r;
            break;
        }
    }

    if (toDelete != null) {
        rooms.remove(toDelete);
        saveRoomsToFile();
        System.out.println("Room " + roomNo + " deleted successfully.");
    } else {
        System.out.println("Room not found.");
    }
}


}
