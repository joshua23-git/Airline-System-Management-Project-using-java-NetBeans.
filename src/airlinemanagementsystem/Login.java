package airlinemanagementsystem;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import java.sql.*;
public class Login extends JFrame implements ActionListener {
    //Goble
    JButton submit,reset,close;
    JTextField tfusername;
    JPasswordField tfpassword;
    public Login(){
        //ADD COLOR TO PANEL
        getContentPane().setBackground(Color.black);
        setLayout(null);
        //CONTAIN
        
        //ADMIN
        JLabel lbadmin=new JLabel ("ADMIN LOGIN");
        lbadmin.setBounds(100,20,170,20);
        lbadmin.setFont(new Font("SANS_SERIF",Font.BOLD,20));
        lbadmin.setForeground(Color.white);
        add(lbadmin);
        
        //USERNAME
        JLabel lbusername=new JLabel ("USERNAME :");
        lbusername.setBounds(40,90,100,20);
        lbusername.setForeground(Color.white);
        lbusername.setFont(new Font("SANS_SERIF",Font.BOLD,15));
        add(lbusername);
        
        //BOXFIELD
        tfusername=new JTextField();
        tfusername.setBounds(150, 90, 150,25);
        tfusername.setMargin(new Insets(0,10,0,0));
        tfusername.setFont(new Font("SANS_SERIF",Font.BOLD,15));
        //tfusername.setBorder(null);
        add(tfusername);
        
        //PASSWORD
        JLabel lbpassword=new JLabel ("PASSWORD :");
        lbpassword.setBounds(40,140,100,20);
        lbpassword.setForeground(Color.white);
        lbpassword.setFont(new Font("SANS_SERIF",Font.BOLD,15));
        add(lbpassword);
        
        //PASSWORDFIELD
        tfpassword=new JPasswordField();
        tfpassword.setBounds(150, 140, 150,25);
        tfpassword.setMargin(new Insets(0,10,0,0));
        tfpassword.setFont(new Font("SANS_SERIF",Font.BOLD,15));
        //tfpassword.setBorder(null);
        add(tfpassword);
        
        //BUTTONS
        reset=new JButton("RESET");
        reset.setBounds(50, 190,90,35);
        reset.setFont(new Font("SANS_SERIF",Font.BOLD,13));
        reset.addActionListener(this);
        reset.setBackground(Color.black);
        reset.setBorder(null);
        reset.setBorder(new LineBorder(Color.WHITE, 3));
        reset.setForeground(Color.WHITE);
        add(reset);
        
        submit=new JButton("SUBMIT");
        submit.setBounds(190, 190,90,35);
        submit.setFont(new Font("SANS_SERIF",Font.BOLD,13));
        submit.addActionListener(this);
        submit.setBackground(Color.black);
        submit.setBorder(null);
        submit.setBorder(new LineBorder(Color.WHITE, 3));
        submit.setForeground(Color.WHITE);
        add(submit);
        
        close=new JButton("CLOSE");
        close.setBounds(120, 250,90,35);
        close.setFont(new Font("SANS_SERIF",Font.BOLD,13));
        close.addActionListener(this);
        close.setBackground(Color.black);
        close.setBorder(null);
        close.setBorder(new LineBorder(Color.WHITE, 3));
        close.setForeground(Color.WHITE);
        add(close);
                
        
        //PANELSIZE
        setSize(350,350);
        setLocation(600,250);
        setVisible(true);
    }
    
    //DefineOfButton
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == submit){
            String username = tfusername.getText();
            String password = tfpassword.getText();
            try{
                Conn c = new Conn();
                String qurey = "select * from login where username = '"+username+"' and password = '"+password+"'";
                //DDL
                ResultSet rs = c.s.executeQuery(qurey);
                if(rs.next()){
                    new Home();
                    setVisible(false);
                }else{
                    JOptionPane.showMessageDialog(null,"Invaild");
                }
            }catch(Exception e){
                e.printStackTrace();
                
            }
            //hover
            submit.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                // Change the background color when the mouse hovers over the button
                submit.setBackground(Color.white);
                submit.setBorder(new LineBorder(Color.black, 3));
                submit.setForeground(Color.black);// Green when mouse enters
            }

            @Override
            public void mouseExited(MouseEvent e) {
                // Change the background color back when the mouse exits the button
                submit.setBackground(Color.black);
                submit.setBorder(new LineBorder(Color.white, 3));
                submit.setForeground(Color.white);// Original color when mouse exits
            }
        });
            
            
        }
        else if(ae.getSource() == close){
            //hover
             close.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                // Change the background color when the mouse hovers over the button
                close.setBackground(Color.white);
                close.setBorder(new LineBorder(Color.black, 3));
                close.setForeground(Color.black);// Green when mouse enters
            }

            @Override
            public void mouseExited(MouseEvent e) {
                // Change the background color back when the mouse exits the button
                close.setBackground(Color.black);
                close.setBorder(new LineBorder(Color.white, 3));
                close.setForeground(Color.white);// Original color when mouse exits
            }
        });
            setVisible(false);
        }
        else if(ae.getSource() == reset){
            //hover
            reset.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                // Change the background color when the mouse hovers over the button
                reset.setBackground(Color.white);
                reset.setBorder(new LineBorder(Color.black, 3));
                reset.setForeground(Color.black);// Green when mouse enters
            }

            @Override
            public void mouseExited(MouseEvent e) {
                // Change the background color back when the mouse exits the button
                reset.setBackground(Color.black);
                reset.setBorder(new LineBorder(Color.white, 3));
                reset.setForeground(Color.white);// Original color when mouse exits
            }
        });
            
            tfusername.setText("");
            tfpassword.setText("");
        }
    }
    public static void main(String[] args){
        new Login();
    }
}
//r̥
