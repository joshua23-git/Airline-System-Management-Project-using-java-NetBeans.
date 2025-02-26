package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
        
public class AddCustomer extends JFrame implements ActionListener{
    //gobel
    JTextField tfname, tfphone, tfaadhar, tfnationality, tfaddress ;
    JRadioButton rbmale, rbfemale;
    
    //Object
    public AddCustomer(){
        getContentPane().setBackground(Color.white);
        setLayout(null);
        
       
        
        //Heading
        JLabel heading = new JLabel("Add Customer Details");
        heading.setBounds(50,0,500,35);
        heading.setFont(new Font("SANS_SERIF", Font.BOLD,32));
        heading.setForeground(Color.black);
        add(heading);
        
        //Contain
        //name
        JLabel lblname = new JLabel("Name:");
        lblname.setBounds(50,80,150,35);
        lblname.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblname);
        
        tfname = new JTextField();
        tfname.setBounds(180, 80, 210, 35);
        tfname.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        tfname.setMargin(new Insets(0,10,0,0));
        add(tfname);
        
        //nationality
        JLabel lblnationality = new JLabel("Nationality:");
        lblnationality.setBounds(50,160,150,35);
        lblnationality.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblnationality);
        
        tfnationality = new JTextField();
        tfnationality.setBounds(180, 160, 210, 35);
        tfnationality.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        tfnationality.setMargin(new Insets(0,10,0,0));
        add(tfnationality);
        
        //aadhar
        JLabel lblaadhar = new JLabel("Aadhar Number:");
        lblaadhar.setBounds(50,240,150,35);
        lblaadhar.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblaadhar);
        
        tfaadhar = new JTextField();
        tfaadhar.setBounds(180, 240, 210, 35);
        tfaadhar.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        tfaadhar.setMargin(new Insets(0,10,0,0));
        add(tfaadhar);
        
        //address
        JLabel lbladdress = new JLabel("Address:");
        lbladdress.setBounds(50,320,150,35);
        lbladdress.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lbladdress);
        
        tfaddress = new JTextField();
        tfaddress.setBounds(180, 320, 210, 35);
        tfaddress.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        tfaddress.setMargin(new Insets(0,10,0,0));
        add(tfaddress);
        
        //gender
        JLabel lblgender = new JLabel("Gender:");
        lblgender.setBounds(50,400,150,35);
        lblgender.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblgender);
        
        ButtonGroup gendergroup = new ButtonGroup();
        
        rbmale = new JRadioButton("Male");
        rbmale.setBounds(180, 400, 80, 35);
        rbmale.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        rbmale.setBackground(Color.white);
        add(rbmale);
        
        rbfemale = new JRadioButton("Female");
        rbfemale.setBounds(310, 400, 100, 35);
        rbfemale.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        rbfemale.setBackground(Color.white);
        add(rbfemale);

        gendergroup.add(rbmale);
        gendergroup.add(rbfemale);
        
        //phone
        JLabel lblphone = new JLabel("Phone:");
        lblphone.setBounds(50,480,150,35);
        lblphone.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        add(lblphone);
        
        tfphone = new JTextField();
        tfphone.setBounds(180, 480, 210, 35);
        tfphone.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        tfphone.setMargin(new Insets(0,10,0,0));
        add(tfphone);
        
        //button
        JButton save = new JButton("SAVE");
        save.setBackground(Color.black);
        save.setForeground(Color.white);
        save.setFont(new Font("SANS_SERIF", Font.PLAIN,17));
        save.setBounds(50,560,340,35);
        save.addActionListener(this);
        add(save);
        
       
        
        //image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/cust5.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1100,800, Image.SCALE_DEFAULT);
        ImageIcon image = new ImageIcon(i2);
        JLabel lblimage = new JLabel(image);
        lblimage.setBounds(450,0,1100,800);
        add(lblimage);
        
       
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
    }
     public void actionPerformed(ActionEvent ae){
         String name = tfname.getText();
         String nationality = tfnationality.getText();
         String phone = tfphone.getText();
         String address = tfaddress.getText();
         String aadhar = tfaadhar.getText();
         String gender = null;
         if (rbmale.isSelected()) {
             gender = "Male";
         }else {
             gender = "Female";
         }
         
         try{
             Conn conn = new Conn();
             String query = "insert into passenger values('"+name+"','"+nationality+"','"+phone+"','"+address+"','"+aadhar+"','"+gender+"')";
             //DML
             conn.s.executeUpdate(query);
             JOptionPane.showMessageDialog(null,"Customer Details Added SuccessFully");
             setVisible(false);
            
         }catch (Exception e){
             e.printStackTrace();
         }
        
    }
    public static void main(String[] args){
        new AddCustomer();
    }
}
