package Assessment;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.*;

public class Q1_TestNG {

    // 🔹 Cart Storage
    Map<String, Item> cart;

    // 🔹 Item Model (Inner Class → single file maintained)
    class Item {
        String name;
        double price;
        int qty;

        Item(String name, double price, int qty) {
            this.name = name;
            this.price = price;
            this.qty = qty;
        }
    }

    // 🔹 Setup
    @BeforeClass
    public void setup() {
        cart = new HashMap<>();
    }

    // 🔹 Main Test
    @Test
    public void shoppingCartTest() {

        addItem("Laptop", 500, 2);
        addItem("Mouse", 20, 1);

        Assert.assertTrue(itemExists("Laptop"));

        modifyQuantity("Laptop", 3);
        Assert.assertEquals(cart.get("Laptop").qty, 3);

        double total = calculateTotal();
        System.out.println("Total Bill: " + total);
        Assert.assertTrue(total > 0);

        removeItem("Mouse");
        Assert.assertFalse(itemExists("Mouse"));

        clearCart();
        Assert.assertEquals(cart.size(), 0);
    }

    // 🔹 Modular Methods

    public void addItem(String name, double price, int qty) {
        if (price > 1000) throw new RuntimeException("Price exceeds limit");
        if (qty > 10) throw new RuntimeException("Quantity exceeds limit");

        if (cart.containsKey(name)) {
            Item item = cart.get(name);
            int newQty = item.qty + qty;

            if (newQty > 10) throw new RuntimeException("Max quantity exceeded");

            item.qty = newQty;
        } else {
            cart.put(name, new Item(name, price, qty));
        }
    }

    public void removeItem(String name) {
        cart.remove(name);
    }

    public void modifyQuantity(String name, int qty) {
        if (!cart.containsKey(name)) throw new RuntimeException("Item not found");
        if (qty > 10) throw new RuntimeException("Max quantity exceeded");

        cart.get(name).qty = qty;
    }

    public boolean itemExists(String name) {
        return cart.containsKey(name);
    }

    public double calculateTotal() {
        double subtotal = 0;

        for (Item item : cart.values()) {
            double price = item.price;

            // 5% discount if price > 10
            if (price > 10) {
                price = price * 0.95;
            }

            subtotal += price * item.qty;
        }

        double tax = subtotal * 0.08;
        return subtotal + tax;
    }

    public void clearCart() {
        cart.clear();
    }

    // 🔹 Tear Down
    @AfterClass
    public void tearDown() {
        System.out.println("Cart testing completed.");
    }
}