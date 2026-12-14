package ui;
import java.awt.*;
import javax.swing.*;


public class headerPanel extends JPanel{
    
    public headerPanel(){
        /*PANEL LOOK AND SIZE */
        this.setPreferredSize(new Dimension(0, 70));
        this.setBackground(new Color(0, 128, 128));
        this.setLayout(new BorderLayout());
        
       /*LABEL */ 
       JLabel storeName = new JLabel("Sari-Sari Store");
       storeName.setFont(new Font("Monospaced", Font.BOLD,28));
       storeName.setBackground(Color.white);
       storeName.setForeground(Color.white);
       this.add(storeName, BorderLayout.WEST);
       this.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
       
       



    }




}
