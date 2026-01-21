package utils;

import java.util.Scanner;

public class InputValidator {
    static Scanner sc = new Scanner(System.in);

    public static int inputRoomNumber() {
        while (true) {
            System.out.print("Enter room number (1-500): ");
            String input = sc.nextLine();
            if (!input.matches("\\d+")) {
                System.out.println("Invalid! Only numbers allowed.");
                continue;
            }
            int num = Integer.parseInt(input);
            if (num < 1 || num > 500) {
                System.out.println("Room number must be between 1 and 500.");
                continue;
            }
            return num;
        }
    }

    public static double inputPrice() {
        while (true) {
            System.out.print("Enter price (NRS): ");
            String input = sc.nextLine();
            if (!input.matches("\\d+")) {
                System.out.println("Invalid! Numbers only.");
                continue;
            }
            double price = Double.parseDouble(input);
            if (price < 1000 || price > 25000) {
                System.out.println("Price must be between NRS 1000 - 25000.");
                continue;
            }
            return price;
        }
    }

    public static String inputEmail() {
        while (true) {
            System.out.print("Enter email: ");
            String email = sc.nextLine();
            if (email.contains("@")) return email;
            System.out.println("Invalid email format.");
        }
    }

    public static String inputPhone() {
        while (true) {
            System.out.print("Enter phone (10 digits): ");
            String phone = sc.nextLine();
            if (phone.matches("\\d{10}")) return phone;
            System.out.println("Invalid phone number.");
        }
    }
}
