public class CashOnDelivery implements Payment {
    @Override
    public boolean processPayment(double amount) {
        System.out.println("Cash on Delivery selected. Amount to be paid: $" + amount);
        return true;
    }
}