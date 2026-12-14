package logic;

/**
 * The category names used by BOTH the category buttons and the product data.
 * Using constants (instead of retyping the text) prevents typos that would
 * make a category button show no products.
 */
public final class Categories {

    private Categories() { }   // not meant to be instantiated

    public static final String BATH      = "BATH PRODUCTS";
    public static final String CANNED    = "CANNED PRODUCTS";
    public static final String DAIRY     = "DAIRY PRODUCTS";
    public static final String SEASONING = "SEASONING PRODUCTS";
    public static final String SNACK     = "SNACK PRODUCTS";
    public static final String NOODLES   = "NOODLES PRODUCTS";
    public static final String OFFICE    = "OFFICE SUPPLIES";
    public static final String TOBACCO   = "TOBACCO PRODUCTS";
    public static final String OTHERS    = "OTHERS";

    // Same order as the 3x3 grid in the mockup
    public static final String[] ALL = {
        BATH, CANNED, DAIRY,
        SEASONING, SNACK, NOODLES,
        OFFICE, TOBACCO, OTHERS
    };
}
