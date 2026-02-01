
public class b1 {
    private String studentId;
    private String name;
    private int birthYear;
    private double avgScore;

    public b1(String studentId, String name, int birthYear, double avgScore) {
        this.studentId = studentId;
        this.name = name;
        this.birthYear = birthYear;
        this.avgScore = avgScore;
    }

    public void displayInfo() {
        System.out.println("Mã sinh viên: " + studentId);
        System.out.println("Họ tên: " + name);
        System.out.println("Năm sinh: " + birthYear);
        System.out.println("Điểm trung bình: " + avgScore);
        System.out.println();
    }

    public static void main(String[] args) {
        b1 student1 = new b1("SV001", "Phan Thanh", 2000, 9.5);
        b1 student2 = new b1("SV002", "Nguyen Son", 2001, 9.0);

        student1.displayInfo();
        student2.displayInfo();
    }
}
