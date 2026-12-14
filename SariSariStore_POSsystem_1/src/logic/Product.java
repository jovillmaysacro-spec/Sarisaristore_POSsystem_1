package logic;
import java.util.*; 

public class Product {
    private final int productID;
    private final String category;
    private final String name;
    private final List<String> variants = new ArrayList<>();
    private final double price;


    public Product(int productID, String category, String name, double price){
        this.productID = productID;
        this.category = category;
        this.name = name;
        this.price = price;
    }    


    //,methods to get and pass data around

    public int getID(){
        return productID;        
    }

    public String getCategory(){
        return category;
    }

    public String getName(){
        return name;
    }
    

    public double getPrice(){
        return price;
    }

    //list vairants method
    public void addVariant(String flavor){
        if(variants.contains(flavor)){
            return;
        }
        variants.add(flavor);
    }

    public List<String> getVariants(){
        return List.copyOf(variants);

    }


}
