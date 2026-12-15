package ui;
import data.*;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import logic.*;


public class productListPanel extends JPanel{

 //important things method needs to reach
    private final ProductRepository repo;
    private final Runnable onBack;
    private  String currentCategory;
    private final JPanel cardsPanel = new JPanel();
    private final  JTextField searchBar = new JTextField();


    
   public productListPanel(ProductRepository repo, Runnable onBack){
    this.onBack = onBack;
    this.repo = repo;
        
    this.setLayout(new BorderLayout());
    this.add(cardsPanel, BorderLayout.CENTER);
    JPanel searchPanel = new JPanel();
    JPanel buttonsPanel = new JPanel();
    buttonsPanel.setLayout(new GridLayout(1,1,1,1));
    buttonsPanel.setPreferredSize(new Dimension(150,35));
    searchPanel.setLayout(new BorderLayout());
    cardsPanel.setLayout(new GridLayout(4,0,10,10));
    //search bar
   
    JButton searchButton = new JButton("Search");
    //search button properties    

    searchButton.addActionListener(e ->{
      List <Product> results = repo.search(currentCategory, searchBar.getText());     
      cardBuilding(results);
    });
   
    
    //go back button
    JButton backButton = new JButton("BACK");
   
    //Scroll pane
    JScrollPane scrollPane = new JScrollPane(cardsPanel);
    //scrollPane.setCorner(JScrollPane.UPPER_LEFT_CORNER, cardsPanel);
    backButton.addActionListener(e -> {
            onBack.run();

    });
    //backButton.setPreferredSize(new Dimension(150,35));
    //searchButton.setPreferredSize(new Dimension(100, 35));
    //searchPanel.setPreferredSize(new Dimension(0,35));
    searchBar.setPreferredSize(new Dimension(0, 35));
    this.add(searchPanel, BorderLayout.NORTH);
    //this.add(buttonsPanel, BorderLayout.NORTH);

    searchPanel.add(searchBar, BorderLayout.NORTH);
    searchPanel.add(buttonsPanel, BorderLayout.EAST);
    buttonsPanel.add(searchButton);
    buttonsPanel.add(backButton);
    /* 
    searchPanel.add(backButton, BorderLayout.NORTH);
    searchPanel.add(searchButton, BorderLayout.NORTH);
    */
    //cardsPanel.add(searchButton, BorderLayout.EAST);
    this.add(scrollPane, BorderLayout.CENTER);

    
    //button properties




   }

       public void showCategory(String category){
        currentCategory = category;
       List<Product> products = repo.getByCategory(currentCategory);
        cardBuilding(products);
    }

    private void cardBuilding(List<Product> products){//builds the product card when category button is clicked
        //search button properties
    
           //List<Product> products = repo.getByCategory(currentCategory);
        cardsPanel.removeAll();
        for(Product product : products){
           JButton productCards = new JButton(product.getName());
           cardsPanel.add(productCards);
        }    
        cardsPanel.revalidate();
        cardsPanel.repaint();
  


    }




}
