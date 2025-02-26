package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class FlightInfo extends JFrame {
    
    public FlightInfo(){
        getContentPane().setBackground(Color.white);
        setLayout(null);
        
         //Heading
        JLabel heading = new JLabel("Flight Information");
        heading.setBounds(50,0,500,40);
        heading.setFont(new Font("SANS_SERIF", Font.BOLD,32));
        heading.setForeground(Color.black);
        add(heading);
        
        JTable table = new JTable();
        
        table.setRowHeight(30);  // Set the height of each row to 30 pixels
        table.setBackground(Color.white);
        
        
        table.getTableHeader().setFont(new Font("SANS_SERIF", Font.BOLD, 20));  // Set a custom font
        table.getTableHeader().setBackground(Color.black);  // Set header background color
        table.getTableHeader().setForeground(Color.white);
        
        


        

        try{
           Conn conn = new Conn();
           
           //ToCreateTable
           ResultSet rs = conn.s.executeQuery("select * from flight");
           table.setModel(DbUtils.resultSetToTableModel(rs));
           table.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
           
        }catch(Exception e){
            e.printStackTrace();
            
        }
        table.getColumnModel().getColumn(0).setHeaderValue("Flight Code");
        table.getColumnModel().getColumn(1).setHeaderValue("Flight Name");
        table.getColumnModel().getColumn(2).setHeaderValue("Source");
        table.getColumnModel().getColumn(3).setHeaderValue("Destination");
        
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(50, 80, 1450,700);
        add(jsp);
        
        
        
        
        
        setExtendedState(JFrame.MAXIMIZED_BOTH); 
        setVisible(true);
    }
    
    public static void main(String[] args){
        new FlightInfo();
    }
    
}
