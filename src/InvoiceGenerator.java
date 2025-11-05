import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class InvoiceGenerator {
    public static void generateInvoice(Order order) {
        try {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            File dir = new File("data/invoices");
            if (!dir.exists()) dir.mkdirs();

            FileWriter writer = new FileWriter("data/invoices/invoice_" + timestamp + ".txt");
            writer.write("Invoice - " + timestamp + "\n\n");

            for (Product p : order.getProducts()) {
                writer.write(p.getDetails() + "\n");
            }

            writer.write("\nTotal: $" + order.getTotal());
            writer.close();

            System.out.println("Invoice saved successfully.");
        } catch (IOException e) {
            System.out.println("Error generating invoice: " + e.getMessage());
        }
    }
}
