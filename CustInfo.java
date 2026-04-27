import javax.swing.*;

import net.proteanit.sql.DbUtils;

import java.awt.*;
import java.sql.ResultSet;
 class CustInfo extends JFrame {
    JTable table;
    CustInfo(){

        JPanel panel= new JPanel();
        panel.setBounds(5,5,790,540);
        panel.setBackground(new Color(3,45,48));
        add(panel);

        JLabel label = new JLabel("Customers Information");
        label.setBounds(300,15,250,30);
        label.setFont(new Font("Tahoma",Font.BOLD,20));
        label.setForeground(Color.WHITE);
        panel.add(label);

         table = new JTable();
        table.setBounds(0,187,790,300);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.WHITE);
        panel.add(table);

        try {
            conn c = new conn();
            String q = "select * from customer";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
            
        } catch (Exception e) {
            
            e.printStackTrace();
        }





        setLayout(null);
        setLocation(500,150);
        setSize(800,550);
        setVisible(true);
        


    }
    public static void main(String[] args) {
        new CustInfo();
    }
    
}
