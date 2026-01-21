public class Admin {
    private String name;
    private String email;
    private String password;

    public Admin() {
        this.name = "Admin";
        this.email = "admin@gmail.com";
        this.password = "admin123";
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
}
