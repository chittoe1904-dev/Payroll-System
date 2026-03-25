package Default_Package;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem; 
import javax.swing.JOptionPane; 
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;    
import java.sql.Connection;          
import java.sql.DriverManager;       
import java.sql.PreparedStatement;    

public class Dashboard extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    
    private JMenu utilities, master, update, reports;
    
    // Menu for check in and check out
    private JMenuItem mntmCheckIn, mntmCheckOut;
    private String currentUsername = ""; // To store username from Login

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    // for testing
                    Dashboard frame = new Dashboard(0, ""); 
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    // username with Constructor
    public Dashboard(int role, String username) {
        this.currentUsername = username; // store username
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 600, 400);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);

        setTitle("Payroll System Dashboard - Welcome " + username);
        setLocationRelativeTo(null);

        JMenuBar mb = new JMenuBar();
        
        utilities = new JMenu("Utilities");
        utilities.setFont(new Font("Serif", Font.BOLD, 14));
        
        master = new JMenu("Master");
        master.setFont(new Font("Serif", Font.BOLD, 14));
        
        update = new JMenu("Update");
        update.setFont(new Font("Serif", Font.BOLD, 14));
        
        reports = new JMenu("Reports");
        reports.setFont(new Font("Serif", Font.BOLD, 14));

        // Input output menu
        mntmCheckIn = new JMenuItem("Check In");
        mntmCheckIn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                performCheckIn();
            }
        });
        
        mntmCheckOut = new JMenuItem("Check Out");
        mntmCheckOut.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                performCheckOut();
            }
        });

        reports.add(mntmCheckIn);
        reports.add(mntmCheckOut);
        // -------------------------------------------

        mb.add(utilities);
        mb.add(master);
        mb.add(update);
        mb.add(reports);

        setJMenuBar(mb);

        checkRole(role);
    }

    private void checkRole(int role) {
        if (role == 0) {
            master.setVisible(false);
            update.setVisible(false);
            utilities.setVisible(false);
            reports.setText("Attendance"); 
          
        } 
    }

 //  Check In Function 
    private void performCheckIn() {
        // Validation: Login check
        if (currentUsername == null || currentUsername.trim().isEmpty() || currentUsername.equals("") || currentUsername.equals("TestUser")) {
            JOptionPane.showMessageDialog(null, "Please Login first to Check In!");
            return; 
        }

        try {
            //Password check
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo", "root", "LwanWai1904@");
            String sql = "INSERT INTO attendance (username, check_in_time, date) VALUES (?, NOW(), CURDATE())";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, currentUsername);
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Checked In Successfully for " + currentUsername);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error or Already Checked In today!");
            ex.printStackTrace();
        }
    }

    //Check Out Function 
    private void performCheckOut() {
        // Validation: Login check
        if (currentUsername == null || currentUsername.trim().isEmpty() || currentUsername.equals("") || currentUsername.equals("TestUser")) {
            JOptionPane.showMessageDialog(null, "Please Login first to Check Out!");
            return; 
        }

        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo", "root", "LwanWai1904@");
            //to update record before check out with date
            String sql = "UPDATE attendance SET check_out_time = NOW() WHERE username = ? AND date = CURDATE() AND check_out_time IS NULL";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, currentUsername);
            int updated = pst.executeUpdate();
            
            if(updated > 0) {
                JOptionPane.showMessageDialog(null, "Checked Out Successfully!");
            } else {
                JOptionPane.showMessageDialog(null, "Please Check In first or already Checked Out!");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}