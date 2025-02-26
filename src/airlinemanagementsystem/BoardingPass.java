package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

import java.util.*;

        
public class BoardingPass extends JFrame implements ActionListener{
    //gobel
    JTextField  tfpnr;
    JLabel tfname,tfnationality, tfsrc,tfdest,labelfname,labelfcode,tfdate;
    JButton fetchButton;
    
    
    
    //Object
    public BoardingPass(){
        getContentPane().setBackground(Color.white);
        setLayout(null);
        
       
        
        //Heading
        JLabel heading = new JLabel("Boarding Pass");
        heading.setBounds(50,0,500,40);
        heading.setFont(new Font("SANS_SERIF", Font.BOLD,32));
        heading.setForeground(Color.black);
        add(heading);
        
         //image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/front2.jfif"));
        Image i2 = i1.getImage().getScaledInstance(625, 426, Image.SCALE_DEFAULT);
        ImageIcon image = new ImageIcon(i2);
        JLabel lblimage = new JLabel(image);
        lblimage.setBounds(650,0,625, 426);
        add(lblimage);
        
         //WelcomeText
        JLabel heading2 = new JLabel("BlueSky Flights");
        heading2.setBounds(225, 125, 250, 150);
        heading2.setForeground(Color.white);
        heading2.setFont(new Font("SANS_SERIF",Font.BOLD,25));  
        lblimage.add(heading2);
        
        //Contain
        //pnr
        JLabel lblpnr = new JLabel("PNR Details :");
        lblpnr.setBounds(50,80,150,35);
        lblpnr.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblpnr);
        
        tfpnr = new JTextField();
        tfpnr.setBounds(180, 80, 210, 35);
        tfpnr.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        tfpnr.setMargin(new Insets(0,10,0,0));
        add(tfpnr);
        
        //DymanicFrtchingDataUsingAadhar
         //fbutton
        fetchButton = new JButton("ENTER ");
        fetchButton.setBackground(Color.black);
        fetchButton.setForeground(Color.white);
        fetchButton.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        fetchButton.setBounds(425,80,200,35);
        fetchButton.addActionListener(this);
        add(fetchButton);
        
        //name
        JLabel lblname = new JLabel("Name:");
        lblname.setBounds(50,140,150,35);
        lblname.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblname);
        
        tfname = new JLabel();
        tfname.setBounds(180, 140, 150, 35);
        tfname.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(tfname);
        
        //nationality
        JLabel lblnationality = new JLabel("Nationality:");
        lblnationality.setBounds(50,200,150,35);
        lblnationality.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblnationality);
        
        tfnationality = new JLabel();
        tfnationality.setBounds(180, 200, 150, 35);
        tfnationality.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(tfnationality);
        
        
        
        //source
        JLabel lblsrc = new JLabel("Source:");
        lblsrc.setBounds(50,260,150,35);
        lblsrc.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblsrc);
        
        tfsrc = new JLabel();
        tfsrc.setBounds(180, 260, 150, 35);
        tfsrc.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(tfsrc);
        
        //destination
        JLabel lbldest = new JLabel("Destination:");
        lbldest.setBounds(390,260,150,35);
        lbldest.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lbldest);
        
        tfdest = new JLabel();
        tfdest.setBounds(520,260,150,35);
        tfdest.setFont(new Font("SANS_SERIF", Font.PLAIN,17));//notwant
        add(tfdest);
        
         
        //FlightName
        JLabel lblfname = new JLabel("Flight Name:");
        lblfname.setBounds(50,320,150,35);
        lblfname.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblfname);
        
        labelfname = new JLabel();
        labelfname.setBounds(180, 320, 150, 35);
        labelfname.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(labelfname);
        
        //FlightCode
        JLabel lblfcode = new JLabel("Flight Code:");
        lblfcode.setBounds(390,320,150,35);
        lblfcode.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblfcode);
        
        labelfcode = new JLabel();
        labelfcode.setBounds(520, 320, 150, 35);
        labelfcode.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(labelfcode);
        
        //DateOfTravel
        //Date
        JLabel lbldate = new JLabel("Date Of Travel:");
        lbldate.setBounds(50,380,150,35);
        lbldate.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lbldate);
        
        tfdate = new JLabel();
        tfdate.setBounds(180, 380, 150, 35);
        tfdate.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(tfdate);
       
       
       
        setSize(1300,475);
        setLocation(130,130);
        setVisible(true);
    }
     public void actionPerformed(ActionEvent ae){
        
        String pnr = tfpnr.getText();

         try{
             Conn conn = new Conn();
             String query = "select * from reservation where PNR = '"+pnr+"'";
             //DML
             ResultSet rs = conn.s.executeQuery(query);
            if(rs.next()){
                    tfname.setText(rs.getString("name"));
                    tfnationality.setText(rs.getString("nationality"));
                    tfsrc.setText(rs.getString("src"));
                    tfdest.setText(rs.getString("des"));
                    labelfname.setText(rs.getString("flightname"));
                    labelfcode.setText(rs.getString("flightcode"));
                    tfdate.setText(rs.getString("ddate"));
                   
                    
                }else{
                   JOptionPane.showMessageDialog(null,"Enter Correct PNR No"); 
                }


         }catch (Exception e){
            e.printStackTrace(); 
         }
     }
    public static void main(String[] args){
        new BoardingPass();
    }
}
