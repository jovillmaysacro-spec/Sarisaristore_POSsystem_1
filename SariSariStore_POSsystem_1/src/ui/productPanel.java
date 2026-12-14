package ui;
import data.*;
import java.awt.*;
import javax.swing.*;
import logic.*;



public class productPanel extends JPanel{
    
    public productPanel(){
       
        /*PANEL SIZE AND LAYOUT */
        setPreferredSize(new Dimension(648,0));
        setBackground(Color.white);
        setOpaque(true);
        setLayout(new BorderLayout());

        /*TO-DO TOMORROW:
            -'Product Buttons'
            -'CHarge Action Buttons'RYRRYRY
            -'CANCEL PURCHASE' BUTTON
            -'CUSTOMER UTANG TAB AND CUSTOMER PURCHASE TAB'
            -'HARD CODED DATABSE OF SAMPLE INVENTORY DATA'
        */

        /*Tabbed Pane(s) for Purchase and Utang TAbs */
        JTabbedPane customerTab = new JTabbedPane(); //settiung up the tabs
        CardLayout cardLayout = new CardLayout(); //set card layout
        JPanel purchaseCards = new JPanel(cardLayout);//container for the two panels(products and categories)
        JPanel categoryGrid = new JPanel(); //put in the cards layout panel
        JPanel utangPanel = new JPanel();
        //JPanel productList = new JPanel(); //put in the cards layout panel
        categoryGrid.setLayout(new GridLayout(3,3,10,10)); //grid layout for the buttons
        categoryGrid.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        add(customerTab, BorderLayout.CENTER); //adding the tabbed pane to the main product panel
        customerTab.addTab("Customer Purchase", purchaseCards);  //adding the tabs themselves
        customerTab.addTab("Customer Utang", utangPanel);
        

        //product panels
         productListPanel listPanel = new productListPanel(new SampleProductRepository(),
          () -> cardLayout.show(purchaseCards, "categories"));

        /*--ADDING THE PANELS INTO THE CARDS--*/
        purchaseCards.add(categoryGrid, "categories");
        purchaseCards.add(listPanel, "products");
 
      
     


        /*ACTION BAR FOR PURCHASE AND CANCEL BUTTONS */
            JPanel actionBar = new JPanel();
            actionBar.setLayout(new BorderLayout());
            actionBar.setBackground(Color.white);
            actionBar.setPreferredSize(new Dimension(0, 165));
            actionBar.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
            add(actionBar, BorderLayout.SOUTH);
            

        /*PURCHASE AND ACTION BUTTONS */
        JButton purchaseButton = new JButton("CHARGE");
        JButton  cancelButton = new JButton("<html><center> CANCEL<br>PURCHASE </center></html>");

        //customizing the buttons :3
        purchaseButton.setBackground(Color.GREEN);
        purchaseButton.setForeground(Color.WHITE);
        purchaseButton.setFont(new Font("Monospace", Font.BOLD, 38));
        purchaseButton.setPreferredSize(new Dimension(200,0));

        //cancelPurchase button methods
        cancelButton.setBackground(Color.RED);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFont(new Font("Monospace", Font.BOLD, 18));

        //adding the buttons
        actionBar.add(purchaseButton, BorderLayout.EAST);
        actionBar.add(cancelButton, BorderLayout.WEST);

        //PRODUCT LIST PANEL INTEGRATION
        

        

        /*For loop to put all product category buttons in */
        /*Exchanged the name array into a separate category class 
        to avoid typos and mismatches when implementing a database
        */
           /*---CATEGORY BUTTONS/CATEGORY CARD---*/
          for(String name : Categories.ALL){ //enhanced for loop for easy implementation of button click event
            //Adding the buttons
             String label = name.replace(" ", "<br>"); //put line breaks in th label
            JButton button = new JButton("<html><center>" + label + "</center></html>");  
            button.setFont(new Font("MONOSPACED", Font.BOLD, 18));
            categoryGrid.add(button);
            //--Button action event---//
            button.addActionListener(e -> {
                listPanel.showCategory(name);
                 cardLayout.show(purchaseCards, "products"); //purchase grid is showed when button is clicked
                  
             
            });
          }
        



            /*-------CUSTOMER PURCHASE TAB// STATUS: SEMI-COMPLETE-----------*/ 

 
        /*---------CUSTOMER UTANG TAB// STATUS: NO UI PROTOTYPE. RETURN LATER----- */















    }

    //method to show category, used in the butin action event

   


   
}
