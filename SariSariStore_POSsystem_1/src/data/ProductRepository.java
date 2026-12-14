package data;

import logic.Product;
import java.util.List;

/**
 * What the UI is allowed to ask for. The UI only knows this interface,
 * so the hard-coded version can be swapped for a database version later.
 */
public interface ProductRepository {

    List<Product> getAll();

    List<Product> getByCategory(String category);

    // Products in one category whose name contains the text (case-insensitive)
    List<Product> search(String category, String text);
}
