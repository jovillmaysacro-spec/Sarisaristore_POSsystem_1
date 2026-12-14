package ui;
import java.awt.*;
import javax.swing.*;


public class bodyPanel extends JPanel {

    public bodyPanel(){
        /*BODY PANEL - Where the cart and product panel live. This is container ig */
        this.setLayout(new BorderLayout(10,10)); //make gap1
        this.setBorder(BorderFactory.createEmptyBorder(12,10,10,10));

          this.add(new cartPanel(), BorderLayout.WEST);
         this.add(new productPanel(), BorderLayout.CENTER);
      
    


    }



}
