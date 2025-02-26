package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;
import net.proteanit.sql.DbUtils;

public class JourneyDetails extends JFrame implements ActionListener {
    JTable table;
    JTextField pnr;
    JButton show;
    
    
    public JourneyDetails(){
        getContentPane().setBackground(Color.white);
        setLayout(null);
        
         //Heading
        JLabel heading = new JLabel("Journey Details");
        heading.setBounds(55,0,500,35);
        heading.setFont(new Font("SANS_SERIF", Font.BOLD,32));
        heading.setForeground(Color.black);
        add(heading);
        
        JLabel lblpnr = new JLabel("PNR Details");
        lblpnr.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        lblpnr.setBounds(50,80,100,35);
        add(lblpnr);
        
        pnr = new JTextField();
        pnr.setBounds(180, 80, 210, 32);
        pnr.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        pnr.setMargin(new Insets(0,10,0,0));
        add(pnr);
        
        show = new JButton("Show Details");
        show.setBackground(Color.BLACK);
        show.setForeground(Color.WHITE);
        show.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        show.setBounds(50,160,340,35);
        show.addActionListener(this);
        add(show);
        
        
        
        table = new JTable();
        
        table.setRowHeight(30);  // Set the height of each row to 30 pixels
        table.setBackground(Color.white);
        
        
        table.getTableHeader().setFont(new Font("SANS_SERIF", Font.BOLD, 20));  // Set a custom font
        table.getTableHeader().setBackground(Color.black);  // Set header background color
        table.getTableHeader().setForeground(Color.white);
     
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(50, 220, 1450,500);
        jsp.setBackground(Color.white);
        add(jsp);
        
        
        
        setExtendedState(JFrame.MAXIMIZED_BOTH); 
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        try{
           Conn conn = new Conn();
           
           //ToCreateTable
           ResultSet rs = conn.s.executeQuery("select * from reservation where PNR = '"+pnr.getText()+"'");
           if (!rs.isBeforeFirst()){
               JOptionPane.showMessageDialog(null, "No Infomation Found");
               return;
           }
           table.setModel(DbUtils.resultSetToTableModel(rs));
           table.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
           
           table.getColumnModel().getColumn(0).setHeaderValue("PNR No");
           table.getColumnModel().getColumn(1).setHeaderValue("Ticket");
           table.getColumnModel().getColumn(2).setHeaderValue("Aadhar No");
           table.getColumnModel().getColumn(3).setHeaderValue("Name");
           table.getColumnModel().getColumn(4).setHeaderValue("Nationality");
           table.getColumnModel().getColumn(5).setHeaderValue("Flight Name");
           table.getColumnModel().getColumn(6).setHeaderValue("Flight Code");
           table.getColumnModel().getColumn(7).setHeaderValue("Source");
           table.getColumnModel().getColumn(8).setHeaderValue("Destination");
           table.getColumnModel().getColumn(9).setHeaderValue("Date Of Travel");
           
           
        }catch(Exception e){
            e.printStackTrace();
            
        }
    }
    
    public static void main(String[] args){
        new JourneyDetails();
    }
    
}
