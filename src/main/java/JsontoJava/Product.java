package JsontoJava;

public class Product {

    private String productId;
    private String name;
    private double price;
    private int quantity;
    private Warranty warranty;

    public Product() {}

    public Product(String productId, String name, double price, int quantity, Warranty warranty) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.warranty = warranty;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Warranty getWarranty() {
        return warranty;
    }

    public void setWarranty(Warranty warranty) {
        this.warranty = warranty;
    }
}
