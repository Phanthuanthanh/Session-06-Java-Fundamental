import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class b6 {
    private int id;
    private String username;
    private String password;
    private String email;

    public b6(int id, String username, String password, String email) {
        this.id = id;
        this.username = username;
        setPassword(password);
        setEmail(email);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Mật khẩu không được để trống");
        }
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Định dạng email không hợp lệ");
        }
        this.email = email;
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@" +
                "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        Pattern pattern = Pattern.compile(emailRegex);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Username: " + username);
        System.out.println("Email: " + email);
        System.out.println("Password: [Hidden]");
    }

    public static void main(String[] args) {
        try {
            // Kiểm tra user1, mật khẩu và email hợp lệ
            b6 user1 = new b6(1, "phanthanh", "270606", "phanthanh@gmail.com");
            user1.displayInfo();  // Hiển thị thông tin người dùng hợp lệ
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi khi tạo người dùng 1: " + e.getMessage());
        }

        try {
            // Kiểm tra user2, mật khẩu rỗng
            b6 user2 = new b6(2, "sonnguyen", "", "sonnguyen@example.com");
            user2.displayInfo();
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi khi tạo người dùng 2: " + e.getMessage());  // Thông báo lỗi
        }

        try {
            // Kiểm tra user3, email không hợp lệ
            b6 user3 = new b6(3, "nguyenvan", "123456", "nguyenvan.com");
            user3.displayInfo();
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi khi tạo người dùng 3: " + e.getMessage());  // Thông báo lỗi
        }
    }
}
