// PowerShell-safe commands and notes:
// 1) Change directory (quote path because it contains spaces):
//    cd "C:\Users\ramku\Documents\New folder\ECommerceCartSimulator\src"
//
// 2) Compile and run (each on its own line), or use semicolons to run sequentially:
//    javac Payment.java
//    java Payment
// OR single-line:
//    cd "C:\Users\ramku\Documents\New folder\ECommerceCartSimulator\src"; javac Payment.java; java Payment
//
// 3) Call javac/java by full path (use & and quoted paths) — useful if JAVA_HOME not on PATH:
//    & "C:\Program Files\Java\jdk-17\bin\javac.exe" "C:\Users\ramku\Documents\New folder\ECommerceCartSimulator\src\Payment.java"
//    & "C:\Program Files\Java\jdk-17\bin\java.exe" -cp "C:\Users\ramku\Documents\New folder\ECommerceCartSimulator\src" Payment
//
// 4) Install Git (run PowerShell as Administrator if required). Example using winget:
//    # Run PowerShell as Admin, then:
//    winget install --id Git.Git -e --source winget
//    # After install:
//    cd "C:\Users\ramku\Documents\New folder\ECommerceCartSimulator"
//    git --version
//    git init
//    git add .
//    git commit -m "Initial commit"
//
// Notes:
// - Do NOT paste lines that include // comments into PowerShell; PowerShell does not accept // style comments.
// - In PowerShell use # for comments, or remove comments before pasting.
// - Use semicolons (;) or newlines for sequencing commands in PowerShell; avoid cmd's && operator here.

public interface Payment {
    boolean processPayment(double amount);

    // Simple example implementations included as static nested classes
    static class CardPayment implements Payment {
        private final String cardNumber;

        CardPayment(String cardNumber) {
            this.cardNumber = cardNumber;
        }

        @Override
        public boolean processPayment(double amount) {
            System.out.println("Processing card payment of $" + amount + " with card " + cardNumber);
            // Simulate success for positive amounts
            return amount > 0;
        }
    }

    static class PayPalPayment implements Payment {
        private final String account;

        PayPalPayment(String account) {
            this.account = account;
        }

        @Override
        public boolean processPayment(double amount) {
            System.out.println("Processing PayPal payment of $" + amount + " with account " + account);
            return amount > 0;
        }
    }

    // Demo helper
    static void demo() {
        Payment card = new CardPayment("4111-1111-1111-1111");
        Payment paypal = new PayPalPayment("user@example.com");
        double amount = 49.99;
        System.out.println("Card payment success: " + card.processPayment(amount));
        System.out.println("PayPal payment success: " + paypal.processPayment(amount));
    }

    // Make the interface runnable: javac Payment.java && java Payment
    static void main(String[] args) {
        System.out.println("ECommerceCartSimulator Payment demo");
        demo();
        System.out.println();
        System.out.println("To compile and run from command line:");
        System.out.println("cd \"c:\\Users\\ramku\\Documents\\New folder\\ECommerceCartSimulator\\src\"");
        System.out.println("javac Payment.java");
        System.out.println("java Payment");
    }
}
