public class CreditCardPayment implements Payment {
    @Override
    public boolean processPayment(double amount) {
        System.out.println("Paid $" + amount + " via Credit Card.");
        return true;
    }
}