package logic;

import java.util.*; 

/* container for cart item */
public class Cart {
   private final List<CartItem> items = new ArrayList<>();

   
    /*Methods for the Cart thing */

    public void addtoCart(Product product, String variant, int quantity){
        /*increase only quantity */
         if(quantity <= 0){ //checks quantity to reject 0
                return;
            }
        if(variant == null || variant.isBlank()){ //handles products with no flavor/variant
            variant = "";
        }    
        CartItem existing = findItem(product, variant);
            if(existing != null){
              existing.increaseQty(quantity);
                           
            }
         items.add(new CartItem(product, variant, quantity));
      //adds new item if no match   
 }


    public void addtoCart(Product product, int quantity){ //handles adding quantity and product only
    addtoCart(product, "", quantity);   
        }  


     public void addtoCart(Product product){ //only product and adds qty by 1
    addtoCart(product, "", 1);

 }

    public void decreaseQuantity(Product product, String variant){ //decreases quantity
         if(variant == null || variant.isBlank()){ //handles products with no flavor/variant
            variant = "";
        }
            CartItem existing = findItem(product, variant);   
            if(existing == null){
               return;
            }
            existing.decreaseQty();
            if(existing.getQuantity() <= 0){
                items.remove(existing);
            }
    }
 
     public void removeProduct(Product product, String variant){  //removes product regardless of qty
          if(variant == null || variant.isBlank()){ //handles products with no flavor/variant
            variant = "";
        } 
        CartItem existing = findItem(product, variant);
         if(existing != null){
         items.remove(existing);

         }
        }

    public void removeAllItems(){ //clears the cart
        items.removeAll(items); 
    } 

    public List<CartItem> getItems(){ //gets items
        return items;
    }

    public double getTotal(){ //returns total
        double Total = 0;
        for(CartItem item : items){
            Total += item.getlineTotal();
        }
        return Total;
    }

     
    public boolean isEmpty(){ //checks if it's empty
            return true;
        
    }


    private CartItem findItem(Product product, String variant){ //seacrhes through the list for one item
        for(CartItem item : items){                            //used in addtoCart, decrease, and remove methods
            if(item.getProduct().getName().equals(product.getName())
            && item.getVariant().equals(variant))
            {
                return item;
            }
        }
        return null;
    }




















}