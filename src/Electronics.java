public class Electronics extends Product {
    private int warrantyMonths;

    public Electronics(int id, String name, double price, int warrantyMonths) {
        super(id, name, price);
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String getDetails() {
        return name + " (Electronics) - $" + price + " | Warranty: " + warrantyMonths + " months";
    }
}