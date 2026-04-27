import javax.swing.*;

import net.proteanit.sql.DbUtils;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class CustomerInfo extends JFrame {
    JTable table;
    JButton btn;
    CustomerInfo(){
         JPanel panel= new JPanel();
        panel.setBounds(5,5,790,500);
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


        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                setVisible(false);
            }
        });
        


        try {
            conn c = new conn();
            String q = "select * from customer";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
            
        } catch (Exception e) {
            
            e.printStackTrace();
        }

        btn = new JButton("BACK");
        btn.setBounds(100,400,100,25);
        btn.setBackground(Color.BLACK);
        btn.setForeground(Color.WHITE);
        panel.add(btn);

        setSize(800,500);
        setLayout(null);
        setLocation(500,150);
        setVisible(true);

    }
    public static void main(String[] args) {
        new CustomerInfo();
        
    }
    
}
