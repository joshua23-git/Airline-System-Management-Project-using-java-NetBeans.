package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.util.*;

        
public class BookFlight extends JFrame implements ActionListener{
    //gobel
    JTextField  tfaadhar;
    JLabel tfname,tfnationality, tfaddress,labelgender,labelfname,labelfcode;
    JButton fetchButton,flight,bookflight;
    Choice source,destination;
    JDateChooser dcdate;
    
    //Object
    public BookFlight(){
        getContentPane().setBackground(Color.white);
        setLayout(null);
        
       
        
        //Heading
        JLabel heading = new JLabel("Book Flight");
        heading.setBounds(50,0,500,40);
        heading.setFont(new Font("SANS_SERIF", Font.BOLD,32));
        heading.setForeground(Color.black);
        add(heading);
        
        //Contain
        //aadhar
        JLabel lblaadhar = new JLabel("Aadhar Number:");
        lblaadhar.setBounds(50,80,150,35);
        lblaadhar.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblaadhar);
        
        tfaadhar = new JTextField();
        tfaadhar.setBounds(180, 80, 210, 35);
        tfaadhar.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        tfaadhar.setMargin(new Insets(0,10,0,0));
        add(tfaadhar);
        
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
        lblname.setBounds(50,140,150,35);
        lblname.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblname);
        
        tfname = new JLabel();
        tfname.setBounds(180, 140, 210, 35);
        tfname.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(tfname);
        
        //nationality
        JLabel lblnationality = new JLabel("Nationality:");
        lblnationality.setBounds(50,200,150,35);
        lblnationality.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblnationality);
        
        tfnationality = new JLabel();
        tfnationality.setBounds(180, 200, 210, 35);
        tfnationality.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(tfnationality);
        
        
        
        //address
        JLabel lbladdress = new JLabel("Address:");
        lbladdress.setBounds(50,260,150,35);
        lbladdress.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lbladdress);
        
        tfaddress = new JLabel();
        tfaddress.setBounds(180, 260, 210, 35);
        tfaddress.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(tfaddress);
        
        //gender
        JLabel lblgender = new JLabel("Gender:");
        lblgender.setBounds(50,320,150,35);
        lblgender.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblgender);
        
        labelgender = new JLabel();
        labelgender.setBounds(180,320,210,35);
        labelgender.setFont(new Font("SANS_SERIF", Font.PLAIN,17));//notwant
        add(labelgender);
        
        //source
        JLabel lblsource = new JLabel("Source:");
        lblsource.setBounds(50,380,100,35);
        lblsource.setFont(new Font("SANS_SERIF", Font.PLAIN,17));//notwant
        add(lblsource);
        
        //DropDownSourceFromDataBase
       source = new Choice();
       source.setBounds(180, 380, 210, 35);
       source.setBackground(Color.black);
       source.setForeground(Color.white);
       source.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
       add(source);
        
        //destination
        JLabel lbldest = new JLabel("Destination:");
        lbldest.setBounds(50,440,100,35);
        lbldest.setFont(new Font("SANS_SERIF", Font.PLAIN,17));//notwant
        add(lbldest);
        
        //DropDownDestFromDataBase
       destination = new Choice();
       destination.setBounds(180, 440, 210, 35);
       destination.setBackground(Color.black);
       destination.setForeground(Color.white);
       destination.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
       add(destination);
       
       //GetDataFormMySql
       try {
           Conn c = new Conn();
           String query = "select * from flight";
           ResultSet rs = c.s.executeQuery(query);
           
           while(rs.next()) {
               source.add(rs.getString("source"));
               destination.add(rs.getString("destination"));

           }
           
         
           
           
       }catch (Exception e) {
         e.printStackTrace();
       }
       
       
         
        
        //sbutton
        flight = new JButton("FETCH FLIGHT");
        flight.setBackground(Color.black);
        flight.setForeground(Color.white);
        flight.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        flight.setBounds(425,440,200,35);
        flight.addActionListener(this);
        add(flight);
        
        //DateOfTravel
         //Date
        JLabel lbldate = new JLabel("Date Of Travel:");
        lbldate.setBounds(50,500,150,35);
        lbldate.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lbldate);
        
        dcdate = new JDateChooser();
        dcdate.setBounds(180, 500, 210, 35);
        dcdate.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        
        add(dcdate);
        
        //FlightName
        JLabel lblfname = new JLabel("Flight Name:");
        lblfname.setBounds(50,560,150,35);
        lblfname.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblfname);
        
        labelfname = new JLabel();
        labelfname.setBounds(180, 560, 210, 35);
        labelfname.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(labelfname);
        
        //FlightCode
        JLabel lblfcode = new JLabel("Flight Code:");
        lblfcode.setBounds(50,620,150,35);
        lblfcode.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblfcode);
        
        labelfcode = new JLabel();
        labelfcode.setBounds(180, 620, 210, 35);
        labelfcode.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(labelfcode);
        
       
        
        //image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/ticket.jpg"));
        Image i2 = i1.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
        ImageIcon image = new ImageIcon(i2);
        JLabel lblimage = new JLabel(image);
        lblimage.setBounds(650,0, 900, 800);
        add(lblimage);
        
        //FButton
        bookflight = new JButton("BOOK FLIGHT");
        bookflight.setBackground(Color.black);
        bookflight.setForeground(Color.white);
        bookflight.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        bookflight.setBounds(50,680,600,35);
        bookflight.addActionListener(this);
        add(bookflight);
        
        
        
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
    }
     public void actionPerformed(ActionEvent ae){
         if(ae.getSource() == fetchButton){
           String aadhar = tfaadhar.getText();
           
            try{
                Conn conn = new Conn();
                String query = "select * from passenger where aadhar = '"+aadhar+"'";
                //DML
                ResultSet rs = conn.s.executeQuery(query);
                if(rs.next()){
                    tfname.setText(rs.getString("name"));
                    tfnationality.setText(rs.getString("nationality"));
                    tfaddress.setText(rs.getString("address"));
                    labelgender.setText(rs.getString("gender"));
                }else{
                   JOptionPane.showMessageDialog(null,"Enter Correct Aadhar"); 
                }
                
               
            }catch (Exception e){
               e.printStackTrace(); 
            }
         } else if(ae.getSource() == flight){
             String src = source.getSelectedItem();
             String dest = destination.getSelectedItem();
           
            try{
                Conn conn = new Conn();
                String query = "select * from flight where source = '"+src+"' and destination = '"+dest+"'";
                //DML
                ResultSet rs = conn.s.executeQuery(query);
                if(rs.next()){
                    labelfname.setText(rs.getString("f_name"));
                    labelfcode.setText(rs.getString("f_code"));
                    
                }else{
                   JOptionPane.showMessageDialog(null,"No Flight Found"); 
                }
                
               
            }catch (Exception e){
               e.printStackTrace(); 
            }
         } else{
             Random random = new Random();
             String aadhar = tfaadhar.getText();
             String name = tfname.getText();
             String nationality = tfnationality.getText();
             String flightname = labelfname.getText();
             String flightcode = labelfcode.getText();
             String src = source.getSelectedItem();
             String dest = destination.getSelectedItem();
             String ddate = ((JTextField) dcdate.getDateEditor().getUiComponent()).getText();
             
             try{
                Conn conn = new Conn();
                int No = random.nextInt(1000000);
                String query = "insert into reservation values('PNR"+No+"','TIC"+random.nextInt(10000)+"','"+aadhar+"','"+name+"','"+nationality+"','"+flightname+"','"+flightcode+"','"+src+"','"+dest+"','"+ddate+"')" ;
                //DML
                conn.s.executeUpdate(query);
               
                JOptionPane.showMessageDialog(null,"Ticket Booked Successfully.Your PNR No is:'PNR"+No+"'");
                setVisible(false);
             }catch (Exception e){
               e.printStackTrace(); 
            }
         }
     }
    public static void main(String[] args){
        new BookFlight();
    }
}
