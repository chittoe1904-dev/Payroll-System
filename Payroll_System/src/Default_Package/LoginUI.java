package Default_Package;

import java.awt.EventQueue;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.awt.Color;
import java.sql.*;

public class LoginUI extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField uname;
    private JTextField upass;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                LoginUI frame = new LoginUI();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public LoginUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lbl1 = new JLabel("Username");
        lbl1.setHorizontalAlignment(SwingConstants.CENTER);
        lbl1.setBounds(103, 106, 71, 14);
        lbl1.setFont(new Font("Arial", Font.BOLD, 14));
        contentPane.add(lbl1);

        JLabel lbl2 = new JLabel("Password");
        lbl2.setHorizontalAlignment(SwingConstants.CENTER);
        lbl2.setBounds(103, 145, 68, 14);
        lbl2.setFont(new Font("Arial", Font.BOLD, 14));
        contentPane.add(lbl2);

        JLabel lbl3 = new JLabel("WELCOME TO PAYGEN");
        lbl3.setHorizontalAlignment(SwingConstants.CENTER);
        lbl3.setBounds(103, 21, 227, 38);
        lbl3.setFont(new Font("SansSerif", Font.BOLD, 20));
        contentPane.add(lbl3);

        uname = new JTextField();
        uname.setHorizontalAlignment(SwingConstants.CENTER);
        uname.setBounds(188, 102, 142, 25);
        contentPane.add(uname);

        upass = new JTextField();
        upass.setHorizontalAlignment(SwingConstants.CENTER);
        upass.setBounds(190, 141, 140, 25);
        contentPane.add(upass);

        JButton login = new JButton("Log in");
        login.setBounds(115, 205, 89, 25);
        login.setForeground(Color.WHITE);
        login.setBackground(new Color(0, 0, 139));
        login.setFont(new Font("Arial", Font.BOLD, 14));
        contentPane.add(login);

        login.addActionListener(_ -> {
            String uzn = uname.getText();
            String pxy = upass.getText();

            String url = "jdbc:mysql://localhost:3306/swing_demo"; 
            String dbUser = "root";
            String dbPass = "LwanWai1904@";

            try {
                Connection con = DriverManager.getConnection(url, dbUser, dbPass);
                             
                String sql = "SELECT * FROM account WHERE Username=? AND Password=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, uzn);
                pst.setString(2, pxy);

                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    // Role In Database
                    int userRole = rs.getInt("Role"); 
                    
                    JOptionPane.showMessageDialog(null, "Login Successful");
                    setVisible(false); 
                    
                    //userRole to splash
                    new Splash(userRole, uzn).setVisible(true); 
                    
                } else {
                    JOptionPane.showMessageDialog(null, "Login Fail! Please Sign UP! or Check Username and Password.");
                    setVisible(false);
                    new LoginUI().setVisible(true); 
                }
                con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Database Error: " + ex.getMessage());
            }
        });

        JButton signupUI = new JButton("Sign Up");
        signupUI.setBounds(226, 205, 89, 25);
        signupUI.addActionListener(new ActionListener() {
        	@Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                SignupUI s = new SignupUI();
                s.setVisible(true);
            }
        });
        signupUI.setForeground(Color.WHITE);
        signupUI.setBackground(new Color(0, 0, 139));
        signupUI.setFont(new Font("Arial", Font.BOLD, 14));
        contentPane.add(signupUI);
        
        JLabel lblNewLabel = new JLabel("");
        lblNewLabel.setVerticalAlignment(SwingConstants.TOP);
        lblNewLabel.setHorizontalAlignment(SwingConstants.TRAILING);
        lblNewLabel.setIcon(new ImageIcon(LoginUI.class.getResource("/Icons/payroll 10.png")));
        lblNewLabel.setBounds(0, 0, 434, 262);
        contentPane.add(lblNewLabel);
       
    }
        }