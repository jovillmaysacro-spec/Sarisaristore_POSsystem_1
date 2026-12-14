package logic;


public class CartItem {
    private final Product product; //using composition so it can have a product AND quantity
    private final String variant;
    private int quantity;
    

        public CartItem(Product product, String variant, int quantity){
            this.product = product;
            this.variant = variant;
            this.quantity = quantity;
    }

    //methods for increase, decrease, get quantity and get line total

    public Product getProduct(){
        return product;
    }

    public String getVariant(){
        return variant;
    }

    public int increaseQty(int amount){       
        return quantity++;
    }

    public int decreaseQty(){
            return quantity--;
    }

    public int getQuantity(){
            return quantity;
    }

    public double getlineTotal(){
            return product.getPrice() * quantity;
    }



}
