public class b2 {
    private String username;
    private String password;
    private String email;

    public b2(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public void changePassword(String newPassword) {
        this.password = newPassword;
    }

    public void displayInfo() {
        System.out.println("Username: " + username);
        System.out.println("Email: " + email);
        System.out.println("Password: *****");
    }

    public static void main(String[] args) {
        b2 account = new b2("Phanthanh", "270606", "phanthanh@gmail.com");
        account.displayInfo();
        account.changePassword("phanthanh2706@gmail.com");
        account.displayInfo();
    }
}
