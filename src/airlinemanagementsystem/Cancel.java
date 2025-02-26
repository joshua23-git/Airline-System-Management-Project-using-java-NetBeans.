package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

import java.util.*;

        
public class Cancel extends JFrame implements ActionListener{
    //gobel
    JTextField  tfpnr;
    JLabel tfname,cancellationno, lblcode,lbldateoftravel;
    JButton fetchButton,flight;
    
    
    //Object
    public Cancel(){
        getContentPane().setBackground(Color.white);
        setLayout(null);
        
        //RandomCancellationNo
        Random random = new Random();
        
       
        
        //Heading
        JLabel heading = new JLabel("Cancellation");
        heading.setBounds(50,0,500,40);
        heading.setFont(new Font("SANS_SERIF", Font.BOLD,32));
        heading.setForeground(Color.black);
        add(heading);
        
        //Contain
        //pnrno
        JLabel lblpnr = new JLabel("PNR Number:");
        lblpnr.setBounds(50,80,150,35);
        lblpnr.setFont(new Font("SANS_SERIF", Font.PLAIN,17)); 
        add(lblpnr);
        
        tfpnr = new JTextField();
        tfpnr.setBounds(200, 80, 210, 35);
        tfpnr.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        tfpnr.setMargin(new Insets(0,10,0,0));
        add(tfpnr);
        
        //DymanicFrtchingDataUsingAadhar
         //fbutton
        fetchButton = new JButton("FETCH DETAILS");
        fetchButton.setBackground(Color.black);
        fetchButton.setForeground(Color.white);
        fetchButton.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        fetchButton.setBounds(425,80,200,35);
        fetchButton.addActionListener(this);
        add(fetchButton);
        
        //name
        JLabel lblname = new JLabel("Name:");
        lblname.setBounds(50,160,150,35);
        lblname.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblname);
        
        tfname = new JLabel();
        tfname.setBounds(200, 160, 210, 35);
        tfname.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(tfname);
        
        //CancellationNo
        JLabel lblcancel = new JLabel("Cancellation Number:");
        lblcancel.setBounds(50,240,200,35);
        lblcancel.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblcancel);
        
        cancellationno = new JLabel(""+random.nextInt(1000000));
        cancellationno.setBounds(225, 240, 210, 35);
        cancellationno.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(cancellationno);
        
        
        
        //flightcode
        JLabel lblflightc = new JLabel("Flight Code:");
        lblflightc.setBounds(50,320,150,35);
        lblflightc.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblflightc);
        
        lblcode = new JLabel();
        lblcode.setBounds(200, 320, 210, 35);
        lblcode.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblcode);
        
        //date
        JLabel lbldate = new JLabel("Date:");
        lbldate.setBounds(50,400,150,35);
        lbldate.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lbldate);
        
        lbldateoftravel = new JLabel();
        lbldateoftravel.setBounds(200,400,210,35);
        lbldateoftravel.setFont(new Font("SANS_SERIF", Font.PLAIN,17));//notwant
        add(lbldateoftravel);
        
       //cbutton
        flight = new JButton("CANCEL");
        flight.setBackground(Color.black);
        flight.setForeground(Color.white);
        flight.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        flight.setBounds(50,480,570,35);
        flight.addActionListener(this);
        add(flight);
        
        
        //image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/c3.jpg"));
        Image i2 = i1.getImage().getScaledInstance(500, 500, Image.SCALE_DEFAULT);
        ImageIcon image = new ImageIcon(i2);
        JLabel lblimage = new JLabel(image);
        lblimage.setBounds(850,100, 500, 500);
        add(lblimage);
        
        
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
    }
     public void actionPerformed(ActionEvent ae){
         if(ae.getSource() == fetchButton){
           String pnr = tfpnr.getText();
           
            try{
                Conn conn = new Conn();
                String query = "select * from reservation where PNR = '"+pnr+"'";
                //DML
                ResultSet rs = conn.s.executeQuery(query);
                if(rs.next()){
                    tfname.setText(rs.getString("name"));
                    lblcode.setText(rs.getString("flightcode"));
                    lbldateoftravel.setText(rs.getString("ddate"));
                    
                }else{
                   JOptionPane.showMessageDialog(null,"Enter Correct PNR"); 
                }
                
               
            }catch (Exception e){
               e.printStackTrace(); 
            }
         } else if(ae.getSource() == flight){
             String name = tfname.getText();
             String pnr = tfpnr.getText();
             String cancelno = cancellationno.getText();
             String fcode = lblcode.getText();
             String ddate = lbldateoftravel.getText();
           
            try{
                Conn conn = new Conn();
                String query = "insert into cancel values ('"+pnr+"','"+name+"','"+cancelno+"','"+fcode+"','"+ddate+"')";
                //DML
                conn.s.executeUpdate(query);
                conn.s.executeUpdate("delete from reservation where PNR ='"+pnr+"'");
                JOptionPane.showMessageDialog(null,"Tricket Cancelled");
                setVisible(false);
                
            }catch (Exception e){
               e.printStackTrace(); 
            }
         } 
     }
    public static void main(String[] args){
        new Cancel();
    }
}
