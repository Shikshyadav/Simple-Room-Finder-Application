import models.Customer;
import services.CustomerService;
import services.RoomService;
import utils.InputValidator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RoomService roomService = new RoomService();
        CustomerService customerService = new CustomerService();

        while (true) {
            System.out.println("\n=== ROOM FINDER ===");
            System.out.println("1. Customer Login");
            System.out.println("2. Customer Signup");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            int ch = Integer.parseInt(sc.nextLine());

            switch (ch) {
                case 1:
                    Customer c1 = customerService.loginCustomer();
                    if (c1 != null) customerMenu(sc, c1, roomService);
                    break;
                case 2:
                    Customer c2 = customerService.signupCustomer();
                    customerMenu(sc, c2, roomService);
                    break;
                case 3:
                    if (adminLogin(sc)) adminMenu(sc, roomService, customerService);
                    break;
                case 4:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static boolean adminLogin(Scanner sc) {
        System.out.print("Admin Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();
        if (email.equals("admin@roomfinder.com") && pass.equals("admin123")) {
            System.out.println("Admin login successful!");
            return true;
        }
        System.out.println("Incorrect admin credentials.");
        return false;
    }

    private static void customerMenu(Scanner sc, Customer c, RoomService roomService) {
        while (true) {
            System.out.println("\n--- CUSTOMER MENU ---");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Logout");
            System.out.print("Choose: ");
            int ch = Integer.parseInt(sc.nextLine());

            switch (ch) {
                case 1: roomService.viewAvailableRooms(); break;
                case 2:
                    int roomNo = InputValidator.inputRoomNumber();
                    roomService.bookRoom(roomNo, c.getEmail());
                    break;
                case 3: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void adminMenu(Scanner sc, RoomService roomService, CustomerService customerService) {
    while (true) {
        System.out.println("\n--- ADMIN MENU ---");
        System.out.println("1. View All Rooms");
        System.out.println("2. View Available Rooms");
        System.out.println("3. View Booked Rooms");
        System.out.println("4. Add Rooms");
        System.out.println("5. View Customers");
        System.out.println("6. Delete Room");       // <-- new
        System.out.println("7. Delete Customer");   // <-- new
        System.out.println("8. Logout");
        System.out.print("Choose: ");
        int ch = Integer.parseInt(sc.nextLine());

        switch (ch) {
            case 1: roomService.viewAllRooms(); break;
            case 2: roomService.viewAvailableRooms(); break;
            case 3: roomService.viewBookedRooms(); break;
            case 4: roomService.addRooms(); break;
            case 5:
                if (customerService.getAllCustomers().size() == 0) {
                    System.out.println("No customers yet.");
                } else {
                    for (Customer c : customerService.getAllCustomers()) System.out.println(c);
                }
                break;
            case 6: roomService.deleteRoom(); break;
            case 7: customerService.deleteCustomer(); break;
            case 8: return;
            default: System.out.println("Invalid choice.");
        }
    }
}

        }
    

