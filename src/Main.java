import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cart cart = CartManager.getCart();

        // Sample products
        Product p1 = new Electronics(1, "Laptop", 800.0, 12);
        Product p2 = new Grocery(2, "Rice", 40.0, "2026-01-01");

        while (true) {
            System.out.println("\n== E-Commerce Cart Simulator ==");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println(p1.getDetails());
                    System.out.println(p2.getDetails());
                    break;

                case 2:
                    System.out.print("Enter product ID to add (1 or 2): ");
                    int pid = sc.nextInt();
                    if (pid == 1) cart.addProduct(p1);
                    else if (pid == 2) cart.addProduct(p2);
                    else System.out.println("Invalid product ID.");
                    break;

                case 3:
                    cart.viewCart();
                    break;

                case 4:
                    if (cart.isEmpty()) {
                        System.out.println("Cart is empty. Cannot checkout.");
                        break;
                    }

                    System.out.println("Select payment method:\n1. Credit Card\n2. Cash on Delivery");
                    int payOpt = sc.nextInt();
                    Payment payment;

                    if (payOpt == 1) payment = new CreditCardPayment();
                    else payment = new CashOnDelivery();

                    double total = cart.getTotal();
                    if (payment.processPayment(total)) {
                        Order order = new Order(cart.getItems(), total);
                        InvoiceGenerator.generateInvoice(order);
                        cart.clearCart();
                        System.out.println("Order placed successfully!");
                    } else {
                        System.out.println("Payment failed.");
                    }
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
