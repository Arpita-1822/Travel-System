package travel.management.system;

import java.awt.Choice;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import javax.swing.*;

public class BookPackage extends JFrame implements ActionListener {
    
    Choice cpackage;
    JTextField tfpersons;
    String username;
    JLabel labelusername, labelid, labelnumber, labelprice, labelphone;
    JButton checkprice, bookpackage, back;
    BookPackage(String username) {
        this.username = username;
        setBounds(300, 50, 880, 600);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel text = new JLabel("BOOK PACKAGE");
        text.setBounds(100, 10, 200, 30);
        text.setFont(new Font("Tahome", Font.BOLD, 20));
        add(text);
        
        JLabel lblusername = new JLabel("Username");
        lblusername.setFont(new Font("Tahome", Font.PLAIN, 16));
        lblusername.setBounds(40, 70, 100, 20);
        add(lblusername);
        
        labelusername = new JLabel();
        labelusername.setFont(new Font("Tahome", Font.PLAIN, 16));
        labelusername.setBounds(250, 70, 200, 20);
        add(labelusername);
        
        JLabel lblselectpackage = new JLabel("Select Package");
        lblselectpackage.setFont(new Font("Tahome", Font.PLAIN, 16));
        lblselectpackage.setBounds(40, 110, 150, 20);
        add(lblselectpackage);
        
       cpackage = new Choice();
       cpackage.add("GOLDEN PACKAGE");
       cpackage.add("SILVER PACKAGE");
       cpackage.add("BRONZE PACKAGE");
       cpackage.setBounds(250, 110, 200, 20);
       add(cpackage);
       
        JLabel lblpersons = new JLabel("Total Persons");
        lblpersons.setFont(new Font("Tahome", Font.PLAIN, 16));
        lblpersons.setBounds(40, 150, 150, 25);
        add(lblpersons);
        
        tfpersons = new JTextField();
        tfpersons.setBounds(250, 150, 200, 25);
        add(tfpersons);
        
        JLabel lblid = new JLabel("Id");
        lblid.setFont(new Font("Tahome", Font.PLAIN, 16));
        lblid.setBounds(40, 190, 150, 20);
        add(lblid);
        
        labelid = new JLabel();
        labelid.setBounds(250, 190, 200, 25);
        add(labelid);
        
        JLabel lblnumber = new JLabel("Number");
        lblnumber.setFont(new Font("Tahome", Font.PLAIN, 16));
        lblnumber.setBounds(40, 230, 150, 25);
        add(lblnumber);
        
        labelnumber = new JLabel();
        labelnumber.setBounds(250, 230, 150, 25);
        add(labelnumber);
        
        JLabel lblphone = new JLabel("Phone");
        lblphone.setFont(new Font("Tahome", Font.PLAIN, 16));
        lblphone.setBounds(40, 270, 150, 20);
        add(lblphone);
        
        labelphone = new JLabel();
        labelphone.setBounds(250, 270, 200, 25);
        add(labelphone);
        
        JLabel lblprice = new JLabel("Total Price");
        lblprice.setFont(new Font("Tahome", Font.PLAIN, 16));
        lblprice.setBounds(40, 310, 150, 25);
        add(lblprice);
        
        labelprice = new JLabel();
        labelprice.setBounds(250, 310, 150, 25);
        add(labelprice);
        
        try {
            Conn conn = new Conn();
            String query =  "select * from customer where username = '"+username+"'";
            ResultSet rs = conn.s.executeQuery(query);
            while(rs.next()) {
                labelusername.setText(rs.getString("username"));
                labelid.setText(rs.getString("Id"));
                labelnumber.setText(rs.getString("Number"));
                labelphone.setText(rs.getString("Phone"));
            }
            
        } catch(Exception e) {
            e.printStackTrace();
        }
        
        checkprice = new JButton("Check Price");
        checkprice.setBackground(Color.BLACK);
        checkprice.setForeground(Color.WHITE);
        checkprice.setBounds(60, 380, 120, 25);
        checkprice.addActionListener(this);
        add(checkprice);
        
        bookpackage = new JButton("Book Package");
        bookpackage.setBackground(Color.BLACK);
        bookpackage.setForeground(Color.WHITE);
        bookpackage.setBounds(200, 380, 120, 25);
        bookpackage.addActionListener(this);
        add(bookpackage);
        
        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(340, 380, 120, 25);
        back.addActionListener(this);
        add(back);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/Bookpackage.jpg"));
        Image i2 = i1.getImage().getScaledInstance(500, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel imageLabel = new JLabel(i3);
        imageLabel.setBounds(490, 50, 350, 400);
        add(imageLabel);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
     if (ae.getSource() == checkprice) {
         String pack = cpackage.getSelectedItem();
         int cost = 0;
         if(pack.equals("GOLDEN PACKAGE")) {
             cost += 12000;
         } else if(pack.equals("SILVER PACKAGE")) {
             cost += 25000;
         } else {
             cost += 32000;
         }
         
         int persons = Integer.parseInt(tfpersons.getText());
         cost *= persons;
         labelprice.setText("Rs" + cost);
        
     } else if (ae.getSource() == bookpackage) {
         try {
             Conn c = new Conn();
             c.s.executeUpdate("insert into bookpackage values('"+labelusername.getText()+"', '"+cpackage.getSelectedItem()+"', '"+tfpersons.getText()+"', '"+labelid.getText()+"', '"+labelnumber.getText()+"', '"+labelphone.getText()+"', '"+labelprice.getText()+"')");
             
             JOptionPane.showMessageDialog(null, "Package Booked Successfully");
             setVisible(false);
             
         } catch(Exception e) {
             e.printStackTrace();
         }
     } else {
         setVisible(false);
     } 
    }
    
    public static void main(String[] args) {
        new BookPackage("parth");
        
    }
    
}
