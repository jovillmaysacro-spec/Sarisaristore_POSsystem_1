package data;

import static logic.Categories.*;

import logic.Product;
import java.util.ArrayList;
import java.util.List;

/**
 * TEMPORARY: hard-coded sample data for building and testing.
 * Replace with a database-backed repository later (same interface).
 *
 * Rules used in this data:
 *  - Sizes are separate products (e.g. Alaska 168g and Alaska 300g).
 *  - Variants are flavors/scents only, and never change the price.
 *  - Every product NAME is unique, because the cart matches on name + variant.
 */
public class SampleProductRepository implements ProductRepository {

    private final List<Product> products = new ArrayList<>();
    private int nextId = 1;

    public SampleProductRepository() {

        // ---------- DAIRY (11 items, enough to test the scrolling grid) ----------
        add(DAIRY, "Bear Brand Swak Pack", 12.00, "Milk", "Choco");
        add(DAIRY, "Milo Chocolate Drink Sachet", 12.00);
        add(DAIRY, "BirchTree Sachet", 12.00);
        add(DAIRY, "Energen Sachet", 13.00, "Chocolate", "Vanilla");
        add(DAIRY, "Alaska Sweetened Condensed Creamer 168g", 25.00);
        add(DAIRY, "Alaska Sweetened Condensed Creamer 300g", 48.00);
        add(DAIRY, "Jersey Sweetened Condensed Creamer", 25.00);
        add(DAIRY, "Liberty Condensada", 25.00);
        add(DAIRY, "Angel Sweetened Condensed Creamer", 25.00);
        add(DAIRY, "Alaska Evaporated Filled Milk 154ml", 28.00);
        add(DAIRY, "Nestle All Purpose Cream 250ml", 45.00);

        // ---------- BATH ----------
        add(BATH, "Safeguard Bar Soap 60g", 24.00, "White", "Lemon");
        add(BATH, "Safeguard Bar Soap 130g", 52.00, "White", "Lemon");
        add(BATH, "Sunsilk Shampoo Sachet", 7.00, "Black Shine", "Soft and Smooth");
        add(BATH, "Head and Shoulders Sachet", 8.00);
        add(BATH, "Colgate Toothpaste 25g", 20.00);
        add(BATH, "Cotton Buds 100s", 18.00);

        // ---------- CANNED ----------
        add(CANNED, "Ligo Sardines 155g", 24.00, "Tomato Sauce", "Hot and Spicy");
        add(CANNED, "Century Tuna 155g", 38.00, "Flakes in Oil", "Hot and Spicy", "Adobo");
        add(CANNED, "Argentina Corned Beef 150g", 38.00);
        add(CANNED, "Purefoods Corned Beef 150g", 65.00);

        // ---------- SEASONING ----------
        add(SEASONING, "Maggi Magic Sarap 8g", 5.00);
        add(SEASONING, "Knorr Sinigang Mix 22g", 12.00, "Original", "Sampalok with Gabi");
        add(SEASONING, "Datu Puti Vinegar 385ml", 20.00);
        add(SEASONING, "Datu Puti Soy Sauce 385ml", 22.00);
        add(SEASONING, "Iodized Salt 250g", 12.00);

        // ---------- SNACK ----------
        add(SNACK, "Piattos 40g", 15.00, "Cheese", "Sour Cream", "Roast Beef");
        add(SNACK, "Piattos 85g", 28.00, "Cheese", "Sour Cream", "Roast Beef");
        add(SNACK, "Nova 40g", 15.00, "Homestyle BBQ", "Cheddar");
        add(SNACK, "Chippy 27g", 10.00);
        add(SNACK, "Skyflakes Single Pack", 8.00);
        add(SNACK, "Choc Nut", 3.00);

        // ---------- NOODLES ----------
        add(NOODLES, "Lucky Me Pancit Canton 60g", 16.00, "Original", "Chilimansi", "Calamansi", "Sweet and Spicy");
        add(NOODLES, "Lucky Me Pancit Canton 80g", 21.00, "Original", "Chilimansi", "Calamansi", "Sweet and Spicy");
        add(NOODLES, "Lucky Me Instant Mami 55g", 14.00, "Chicken", "Beef");
        add(NOODLES, "Payless Pancit Canton 55g", 14.00, "Original", "Kalamansi");
        add(NOODLES, "Nissin Cup Noodles", 32.00, "Seafood", "Beef");

        // ---------- OFFICE SUPPLIES ----------
        add(OFFICE, "Ballpen", 8.00, "Black", "Blue", "Red");
        add(OFFICE, "Notebook 80 Leaves", 35.00);
        add(OFFICE, "Pad Paper", 12.00);
        add(OFFICE, "Correction Tape", 25.00);
        add(OFFICE, "Scotch Tape", 20.00);

        // ---------- TOBACCO ----------
        add(TOBACCO, "Marlboro Red (stick)", 9.00);
        add(TOBACCO, "Winston Red (stick)", 8.00);
        add(TOBACCO, "Fortune Red (stick)", 5.00);

        // ---------- OTHERS ----------
        add(OTHERS, "Coke Sakto 200ml", 15.00, "Coke", "Sprite", "Royal");
        add(OTHERS, "Mineral Water 500ml", 15.00);
        add(OTHERS, "Mineral Water 1L", 25.00);
        add(OTHERS, "Disposable Lighter", 20.00);
        add(OTHERS, "Eveready Battery AA", 12.00);
        add(OTHERS, "Candle", 5.00);
    }

    // Helper: builds one Product, gives it the next ID, adds its flavors, stores it.
    // "String... flavors" accepts zero or more flavor names.
    private void add(String category, String name, double price, String... flavors) {
        Product p = new Product(nextId++, category, name, price);
        for (String flavor : flavors) {
            p.addVariant(flavor);
        }
        products.add(p);
    }

    @Override
    public List<Product> getAll() {
        return List.copyOf(products);
    }

    @Override
    public List<Product> getByCategory(String category) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getCategory().equals(category)) {
                result.add(p);
            }
        }
        return result;
    }

    @Override
    public List<Product> search(String category, String text) {
        String needle = text.trim().toLowerCase();      // result stored, strings are immutable
        List<Product> result = new ArrayList<>();
        for (Product p : getByCategory(category)) {
            String haystack = p.getName().toLowerCase();
            if (haystack.contains(needle)) {
                result.add(p);
            }
        }
        return result;
    }
}
