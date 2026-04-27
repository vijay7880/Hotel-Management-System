import java.awt.Color;
import java.awt.Font;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;

import net.proteanit.sql.DbUtils;

class Department extends JFrame {
    Department(){
        JPanel panel = new JPanel();
        panel.setBounds(5,5,890,590);
        panel.setBackground(new Color(3,45,48));
        add(panel);

        JTable table = new JTable();
        table.setBounds(20,40,550,400);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.white);
        panel.add(table);
        

        try{
        conn c = new conn();
        String Depat = "Select * from department";
        ResultSet resultSet = c.statement.executeQuery(Depat);
        table.setModel(DbUtils.resultSetToTableModel(resultSet));
        
         if (table.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No data found in the employeeInfo table.");
            } else {
                System.out.println("Rows loaded: " + table.getRowCount());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
            e.printStackTrace();
        }


        



        setLocation(345,100);
        setSize(900,600);
        setLayout(null);
        setVisible(true);


    }
    public static void main(String[] args) {
        new Department();
    }
    
}
