package ui;
import java.awt.*;
import javax.swing.*;


public class SariSariFrame extends JFrame {
    
    public SariSariFrame(){
        super("SariSari POS");
        setSize(1000, 1050);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(0, 206, 209));
        getContentPane().setForeground(new Color(0, 206, 209));

        
        /*LAyout for the Panels */
        setLayout(new BorderLayout());



        /*PANELS */
        add(new headerPanel(), BorderLayout.NORTH);
        add(new bodyPanel(), BorderLayout.CENTER); //Body panel holds both product panel and cart panel
        
            



        setVisible(true);
    }

    
    public static void main(String[] args){
         SwingUtilities.invokeLater(() -> new SariSariFrame());

    }



}
