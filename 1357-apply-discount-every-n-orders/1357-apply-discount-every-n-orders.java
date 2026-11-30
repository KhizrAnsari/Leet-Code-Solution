import java.util.HashMap;
import java.util.Map;

class Cashier {

    private final int n;
    private final int discount;

    private final Map<Integer, Integer> priceById;

    private int customerCount;

    public Cashier(
        int n,
        int discount,
        int[] products,
        int[] prices
    ) {

        this.n = n;
        this.discount = discount;

        this.priceById = new HashMap<>();
        this.customerCount = 0;

        // Build product-to-price mapping
        for (int i = 0; i < products.length; i++) {
            priceById.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {

        customerCount++;

        long subtotal = 0;

        // Calculate total bill
        for (int i = 0; i < product.length; i++) {

            subtotal += (long) amount[i]
                      * priceById.get(product[i]);
        }

        // Apply discount to every nth customer
        if (customerCount % n == 0) {

            return subtotal * (100 - discount) / 100.0;
        }

        return subtotal;
    }
}