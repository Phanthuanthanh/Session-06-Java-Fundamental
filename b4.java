public class b4 {
    private String empId;
    private String name;
    private double salary;

    public b4() {
        this.empId = "Unknown";
        this.name = "Unknown";
        this.salary = 0;
    }

    public b4(String empId, String name) {
        this.empId = empId;
        this.name = name;
        this.salary = 0;
    }

    public b4(String empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }

    public void displayInfo() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        b4 emp1 = new b4();
        emp1.displayInfo();

        System.out.println("---");

        b4 emp2 = new b4("E001", "Phan Thuan Thanh");
        emp2.displayInfo();

        System.out.println("---");

        b4 emp3 = new b4("E002", "Nguyen Duc Anh", 13000000);
        emp3.displayInfo();
    }
}
