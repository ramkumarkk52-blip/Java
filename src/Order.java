import java.util.List;

public class Order {
    private List<Product> products;
    private double total;

    public Order(List<Product> products, double total) {
        this.products = products;
        this.total = total;
    }

    public List<Product> getProducts() { return products; }
    public double getTotal() { return total; }
}
