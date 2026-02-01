public class b3 {
    private String productId;
    private String productName;
    private double price;

    public b3(String productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        setPrice(price);
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Giá không hợp lệ");
        }
    }

    public void displayInfo() {
        System.out.println("Mã sản phẩm: " + productId);
        System.out.println("Tên sản phẩm: " + productName);
        System.out.println("Giá bán: " + price);
    }

    public static void main(String[] args) {
        b3 product = new b3("SP001", "Sản phẩm A", 100);
        product.displayInfo();

        product.setPrice(-50);
        product.displayInfo();
    }
}
