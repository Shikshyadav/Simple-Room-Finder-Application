package models;

public class Customer {
    private String name;
    private String email;
    private String phone;
    private String address;
    private String password;

    public Customer(String name, String email, String phone, String address, String password) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.password = password;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public String getPassword() { return password; }

    @Override
    public String toString() {
        return name + "," + email + "," + phone + "," + address + "," + password;
    }

    public static Customer fromFileString(String line) {
        String[] p = line.split(",");
        return new Customer(p[0], p[1], p[2], p[3], p[4]);
    }
}
