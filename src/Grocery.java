public class Grocery extends Product {
    private String expiryDate;

    public Grocery(int id, String name, double price, String expiryDate) {
        super(id, name, price);
        this.expiryDate = expiryDate;
    }

    @Override
    public String getDetails() {
        return name + " (Grocery) - $" + price + " | Expires: " + expiryDate;
    }
}