
import java.io.*;
import java.util.*;

class ProductSales {

    int quantity;
    double revenue;

    void addSale(int qty, double price) {
        quantity += qty;
        revenue += qty * price;
    }
}

public class Main {

    public static void main(String[] args) {

        String fileName = "sales.csv";

        Map<String, ProductSales> sales =
                new HashMap<>();

        double totalRevenue = 0;
        int totalQuantity = 0;

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(fileName))) {

            String line;
            br.readLine(); // Skip header

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length != 3) {
                    System.out.println(
                            "Skipping invalid row: " + line
                    );
                    continue;
                }

                try {
                    String product = data[0].trim();
                    int quantity = Integer.parseInt(
                            data[1].trim()
                    );
                    double price = Double.parseDouble(
                            data[2].trim()
                    );

                    if (product.isEmpty() ||
                        quantity <= 0 || price < 0) {

                        System.out.println(
                                "Skipping invalid row: " + line
                        );
                        continue;
                    }

                    ProductSales item =
                            sales.computeIfAbsent(
                                    product,
                                    key -> new ProductSales()
                            );

                    item.addSale(quantity, price);

                    totalRevenue += quantity * price;
                    totalQuantity += quantity;

                } catch (NumberFormatException e) {

                    System.out.println(
                            "Invalid numeric data: " + line
                    );
                }
            }

        } catch (IOException e) {

            System.out.println(
                    "File error: " + e.getMessage()
            );
            return;
        }

        if (sales.isEmpty()) {
            System.out.println("No valid sales data found!");
            return;
        }

        System.out.println("\n===== SALES ANALYTICS =====");

        System.out.println(
                "Total Products: " + sales.size()
        );

        System.out.println(
                "Total Items Sold: " + totalQuantity
        );

        System.out.printf(
                "Total Revenue: Rs. %.2f%n",
                totalRevenue
        );

        System.out.println("\nProduct-wise Report:");

        String bestProduct = "";
        double highestRevenue = -1;

        for (Map.Entry<String, ProductSales> entry :
                sales.entrySet()) {

            ProductSales item = entry.getValue();

            System.out.printf(
                    "%s | Quantity: %d | Revenue: Rs. %.2f%n",
                    entry.getKey(),
                    item.quantity,
                    item.revenue
            );

            if (item.revenue > highestRevenue) {
                highestRevenue = item.revenue;
                bestProduct = entry.getKey();
            }
        }

        System.out.println(
                "\nHighest Revenue Product: " + bestProduct
        );

        System.out.printf(
                "Highest Product Revenue: Rs. %.2f%n",
                highestRevenue
        );
    }
}
