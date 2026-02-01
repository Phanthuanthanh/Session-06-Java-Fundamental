
public class b5 {
    private String title;
    private String author;
    private String publisher;
    private int year;

    public b5(String title, String author, String publisher, int year) {
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.year = year;
    }

    public void displayInfo() {
        System.out.println("Title: " + this.title);
        System.out.println("Author: " + this.author);
        System.out.println("Publisher: " + this.publisher);
        System.out.println("Year: " + this.year);
    }

    public static void main(String[] args) {
        b5 book1 = new b5("Java Programming", "John Doe", "Tech Press", 2020);
        book1.displayInfo();
    }
}
