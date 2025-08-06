package travel.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import javax.swing.*;

public class CheckPackage extends JFrame {
    
    CheckPackage(String username) {
        
        setBounds(250, 100, 850, 580);
        
        String[] Package1 = {"GOLD PACKAGE", "6 Days and 7 Nights", "Airport Assistence", "Half Day City Tour", "Daily Buffer", "Soft Drinks Free", "Full Day 3 Island Cruise", "English Speaking Guide", "Book Package", "SUMMER SPECIAL", "Rs 12000/-", "Package1.jpg"};
        String[] Package2 = {"SILVER PACKAGE", "5 Days and 6 Nights", "Toll Free Enterence", "Free Tickets","Meet and Greet at Airport", "Welcome Drinks for arrival", "Night Safari", "Cruise with Dinner", "Book Now", "WINTER SPECIAL", "Rs 24000/-", "Package2.jpg"};
        String[] Package3 = {"BRONZE PACKAGE", "2 Days and 3 Nights", "Return Airfare", "Free Clubbing, Horse Riding & Other Games","River Rafting", "Hard Drinks Free", "Daily Buffet", "BBQ Dinner", "Book Now","WINTER SPECIAL", "Rs 32000/-", "Package3.jpg"};
        
        JTabbedPane tab = new JTabbedPane();
        JPanel p1 = CreatePackage(Package1);
        tab.addTab("Package 1", null, p1);
        
        JPanel p2 = CreatePackage(Package2);
        tab.addTab("Package 2", null, p2);
        
        JPanel p3 = CreatePackage(Package3);
        tab.addTab("Package 3", null, p3);
        
        add(tab);
        
         setVisible(true);
    }
    
    public JPanel CreatePackage(String[] Pack) {
        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(Color.WHITE);
        
        JLabel l1 = new JLabel(Pack[0]);
        l1.setBounds(40, 5, 300, 30);
        l1.setForeground(Color.YELLOW);
        l1.setFont(new Font("Tahoma", Font.BOLD, 30));
        p1.add(l1);
        
        JLabel l2 = new JLabel(Pack[1]);
        l2.setBounds(30, 60, 300, 30);
        l2.setForeground(Color.RED);
        l2.setFont(new Font("Tahoma", Font.BOLD, 20));
        p1.add(l2);
        
        JLabel l3 = new JLabel(Pack[2]);
        l3.setBounds(30, 110, 300, 30);
        l3.setForeground(Color.BLUE);
        l3.setFont(new Font("Tahoma", Font.BOLD, 20));
        p1.add(l3);
        
        JLabel l4 = new JLabel(Pack[3]);
        l4.setBounds(30, 160, 300, 30);
        l4.setForeground(Color.RED);
        l4.setFont(new Font("Tahoma", Font.BOLD, 20));
        p1.add(l4);
        
        JLabel l5 = new JLabel(Pack[4]);
        l5.setBounds(30, 210, 300, 30);
        l5.setForeground(Color.BLUE);
        l5.setFont(new Font("Tahoma", Font.BOLD, 20));
        p1.add(l5);
        
        JLabel l6 = new JLabel(Pack[5]);
        l6.setBounds(30, 260, 300, 30);
        l6.setForeground(Color.RED);
        l6.setFont(new Font("Tahoma", Font.BOLD, 20));
        p1.add(l6);
        
        JLabel l7 = new JLabel(Pack[6]);
        l7.setBounds(30, 310, 300, 30);
        l7.setForeground(Color.BLUE);
        l7.setFont(new Font("Tahoma", Font.BOLD, 20));
        p1.add(l7);
        
        JLabel l8 = new JLabel(Pack[7]);
        l8.setBounds(30, 360, 300, 30);
        l8.setForeground(Color.RED);
        l8.setFont(new Font("Tahoma", Font.BOLD, 20));
        p1.add(l8);
        
        JLabel l9 = new JLabel(Pack[8]);
        l9.setBounds(60, 430, 300, 30);
        l9.setForeground(Color.BLACK);
        l9.setFont(new Font("Tahoma", Font.BOLD, 25));
        p1.add(l9);
        
        JLabel l10 = new JLabel(Pack[9]);
        l10.setBounds(80, 480, 300, 30);
        l10.setForeground(Color.MAGENTA);
        l10.setFont(new Font("Tahoma", Font.BOLD, 25));
        p1.add(l10);
        
        JLabel l11 = new JLabel(Pack[10]);
        l11.setBounds(500, 480, 300, 30);
        l11.setForeground(Color.cyan);
        l11.setFont(new Font("Tahoma", Font.BOLD, 20));
        p1.add(l11);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/"+Pack[11]));
        Image i2 = i1.getImage().getScaledInstance(500, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel imageLabel = new JLabel(i3);
        imageLabel.setBounds(310, 20, 500, 400);
        p1.add(imageLabel);
        
        return p1;
    }
    
    public static void main (String[] args) {
        new CheckPackage("");
    }
    
}
