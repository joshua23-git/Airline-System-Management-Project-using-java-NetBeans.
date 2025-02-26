package airlinemanagementsystem;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
public class Home extends JFrame implements ActionListener {
   
    public Home(){
        setLayout(null);
        //IMAGE
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/front2.jfif"));
        //WeCan'tUseDirectAdd()-->JLabel
        JLabel image = new JLabel(i1);
        image.setBounds(0,0,1600,800);
        add(image);
        
        //CnameText
        JLabel heading = new JLabel("BlueSky Flights");
        heading.setBounds(630, 60, 1500, 550);
        heading.setForeground(Color.white);
        heading.setFont(new Font("SANS_SERIF",Font.BOLD,40));  
        image.add(heading);
        
       
        //WelcomeText
        JLabel para1 = new JLabel ("<html><div style = 'text-align : center;'>"+"<h1>Welcome aboard!</h1>"+"<p>Experience seamless booking, exclusive deals, and hassle-free travel planning-your journey begins here.</p>"+"</div></html>");
        para1.setBounds(270,200, 1500, 550);
        para1.setForeground(Color.white);
        para1.setFont(new Font("SANS_SERIF",Font.BOLD,20));  
        image.add(para1);
        
        
        //MenuBarDetails
        JMenuBar menubar = new JMenuBar();
        setJMenuBar(menubar);
        
        //logo
        // Create a label for the text (name or brand)
        JLabel textLabel = new JLabel("LOGO");
        //textLabel.setBackground(Color.black);
        textLabel.setFont(new Font("SANS_SERIF", Font.BOLD, 35)); // Set the font style and size
        textLabel.setForeground(Color.white); // Set text color (optional)
        textLabel.setPreferredSize(new Dimension(200, 30)); // Adjust size if necessary
        menubar.add(textLabel);
        
        
        //MenuBarDetails
        JMenu details = new JMenu("Details");
        
        details.setBorder(null);
        //MenuBarTicket
        JMenu ticket = new JMenu("Ticket");
        
        ticket.setBorder(null); 
        
        menubar.add(Box.createHorizontalGlue());
        menubar.add(details);
        menubar.add(Box.createHorizontalStrut(30));
        menubar.add(ticket);
        menubar.add(Box.createHorizontalStrut(30)); 
        
        //MenuItemDetails
        JMenuItem flightDetails = new JMenuItem("Flight Details");
        flightDetails.addActionListener(this);
        details.add(flightDetails);
        flightDetails.setBorder(null);
        
        JMenuItem customerDetails = new JMenuItem("Add Customer Details");
        customerDetails.addActionListener(this);
        details.add(customerDetails);
        customerDetails.setBorder(null);
        
        JMenuItem bookFlight = new JMenuItem("Book Flight");
        bookFlight.addActionListener(this);
        details.add(bookFlight);
        bookFlight.setBorder(null);
        
        JMenuItem journeyDetails = new JMenuItem("Journey Details");
        journeyDetails.addActionListener(this);
        details.add(journeyDetails);
        journeyDetails.setBorder(null);
        
        JMenuItem ticketCancellation = new JMenuItem("Ticket Cancellation");
        ticketCancellation.addActionListener(this);
        details.add(ticketCancellation);
        ticketCancellation.setBorder(null);
        
        //MenuItemTicket
        JMenuItem boardingPass = new JMenuItem("Boarding Pass");
        boardingPass.addActionListener(this);
        ticket.add(boardingPass); 
        boardingPass.setBorder(null);
        
         // Set a custom font for the menu items
        Font font = new Font("SANS_SERIF", Font.BOLD, 20); // Set font size to 18
        details.setFont(font);
        ticket.setFont(font);
        flightDetails.setFont(font);
        customerDetails.setFont(font);
        bookFlight.setFont(font);
        journeyDetails.setFont(font);
        ticketCancellation.setFont(font);
        boardingPass.setFont(font);
        
         // Set color of the menu bar
        menubar.setBackground(Color.black); 
        menubar.setBorder(new LineBorder(Color.black, 5));
        
        details.setForeground(Color.white);
        ticket.setForeground(Color.white);
        //MenuItemColor
        flightDetails.setForeground(Color.white);
        flightDetails.setOpaque(true);
        flightDetails.setBackground(Color.black);
        
        customerDetails.setForeground(Color.white);
        customerDetails.setOpaque(true);
        customerDetails.setBackground(Color.black);
        
        bookFlight.setForeground(Color.white);
        bookFlight.setOpaque(true);
        bookFlight.setBackground(Color.black);
        
        journeyDetails.setForeground(Color.white);
        journeyDetails.setOpaque(true); 
        journeyDetails.setBackground(Color.black);
        
        ticketCancellation.setForeground(Color.white);
        ticketCancellation.setOpaque(true);
        ticketCancellation.setBackground(Color.black);
        
        boardingPass.setForeground(Color.white);
        boardingPass.setOpaque(true);
        boardingPass.setBackground(Color.black);
        
       
         //spacing
        //CONTAIN
        //PANELSIZE
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
    }
    
    //DefineOfButtonoverride
    public void actionPerformed(ActionEvent ae){
        String text = ae.getActionCommand();
        
        if(text.equals("Add Customer Details")) {
            new AddCustomer(); //object
        } else if (text.equals("Flight Details")) {
            new FlightInfo();
        }else if (text.equals("Book Flight")) {
            new BookFlight();
        }else if (text.equals("Journey Details")) {
            new JourneyDetails();
        }else if (text.equals("Ticket Cancellation")) {
            new Cancel();
        }else if (text.equals("Boarding Pass")) {
            new BoardingPass();
        }
    }
    public static void main(String[] args){
        new Home();
    }
   
}
