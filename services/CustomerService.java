package services;

import models.Customer;
import utils.InputValidator;
import java.io.*;
import java.util.*;

public class CustomerService {
    private List<Customer> customers;
    private final String filePath = "data/customers.txt";

    public CustomerService() {
        customers = loadCustomersFromFile();
    }

    public Customer signupCustomer() {
    System.out.println("\n--- Customer Signup ---");
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter name: ");
    String name = sc.nextLine();
    String email = InputValidator.inputEmail();
    String phone = InputValidator.inputPhone();
    System.out.print("Enter address: ");   // Any address allowed
    String addr = sc.nextLine();
    System.out.print("Enter password: ");
    String pass = sc.nextLine();

    Customer c = new Customer(name, email, phone, addr, pass);
    customers.add(c);
    saveCustomersToFile();
    System.out.println("Signup successful!");
    return c;
}


    public Customer loginCustomer() {
        System.out.println("\n--- Customer Login ---");
        Scanner sc = new Scanner(System.in);
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        for (Customer c : customers) {
            if (c.getEmail().equals(email) && c.getPassword().equals(pass)) {
                System.out.println("Login successful!");
                return c;
            }
        }
        System.out.println("Invalid credentials.");
        return null;
    }

    private List<Customer> loadCustomersFromFile() {
        List<Customer> list = new ArrayList<>();
        File f = new File(filePath);
        if (!f.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) list.add(Customer.fromFileString(line));
        } catch (Exception e) {
            System.out.println("Error loading customers.");
        }
        return list;
    }

    private void saveCustomersToFile() {
        try {
            File f = new File(filePath);
            f.getParentFile().mkdirs();
            PrintWriter pw = new PrintWriter(new FileWriter(f));
            for (Customer c : customers) pw.println(c.toString());
            pw.close();
        } catch (Exception e) {
            System.out.println("Error saving customers.");
        }
    }

    public List<Customer> getAllCustomers() { return customers; }

    public void deleteCustomer() {
    if (customers.size() == 0) {
        System.out.println("No customers available to delete.");
        return;
    }

    Scanner sc = new Scanner(System.in);
    System.out.print("Enter customer's phone number to delete: ");
    String phone = sc.nextLine();

    Customer toDelete = null;
    for (Customer c : customers) {
        if (c.getPhone().equals(phone)) {
            toDelete = c;
            break;
        }
    }

    if (toDelete != null) {
        customers.remove(toDelete);
        saveCustomersToFile();
        System.out.println("Customer with phone " + phone + " deleted successfully.");
    } else {
        System.out.println("Customer not found.");
    }
}

}
