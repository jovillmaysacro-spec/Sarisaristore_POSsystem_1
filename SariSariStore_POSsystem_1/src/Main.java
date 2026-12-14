import logic.*;


public class Main {
    
    public static void main(String[] args) {
        Product BearBrand = new Product(1,Categories.DAIRY, "Bear Brand Swak Pack 33g",13.0 );
        Product Chippy = new Product(2, Categories.SNACK, "Jack N Jill Chippy BBQ Flavored 110g", 20.0);

        Cart cart = new Cart();
        BearBrand.addVariant("Choco");
        BearBrand.addVariant("Milk");

        cart.addtoCart(Chippy, 2);
        //cart.addtoCart(Chippy);
       
        cart.addtoCart(BearBrand, "Choco", 12);
        

        //testing add methods
        System.out.println("Cart: "+ cart.getItems().size());
        System.out.println("BearBrand Quantity: "+ cart.getItems().get(1).getQuantity());
        System.out.println("Chippy Quantity: "+ cart.getItems().get(0).getQuantity());

        cart.removeProduct(BearBrand, "Choco");
        System.out.println("Current Cart: "+ cart.getItems().size());


    }



}
