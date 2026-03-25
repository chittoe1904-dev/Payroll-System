package Default_Package;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;

public class SignupUI extends JFrame {

  private static final long serialVersionUID = 1L;
  private JPanel contentPane;
  private JTextField textField;
  private JTextField textField_1;
  private JTextField textField_2;
  private JTextField textField_3;
  private JTextField textField_4;

  public static void main(String[] args) {
    EventQueue.invokeLater(new Runnable() {
      public void run() {
        try {
          SignupUI frame = new SignupUI();
          frame.setVisible(true);
        } catch (Exception e) {
          e.printStackTrace();
        }
      }
    });
  }

  public SignupUI() {
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setBounds(100, 100, 450, 300);
    contentPane = new JPanel();
    contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
    setContentPane(contentPane);
    contentPane.setLayout(null);
    
    JLabel lblNewUserRegidter = new JLabel("New User Register");
    lblNewUserRegidter.setBounds(209, 11, 180, 37);
    lblNewUserRegidter.setFont(new Font("SansSerif", Font.BOLD, 20));
    contentPane.add(lblNewUserRegidter);
    
    JLabel lblNewLabel = new JLabel("First Name");
    lblNewLabel.setBounds(168, 59, 75, 14);
    lblNewLabel.setFont(new Font("Arial", Font.BOLD, 14));
    contentPane.add(lblNewLabel);
    
    JLabel lblNewLabel_1 = new JLabel("Last Name");
    lblNewLabel_1.setBounds(168, 89, 83, 14);
    lblNewLabel_1.setFont(new Font("Arial", Font.BOLD, 14));
    contentPane.add(lblNewLabel_1);
    
    JLabel lblNewLabel_1_1 = new JLabel("Username");
    lblNewLabel_1_1.setBounds(168, 121, 83, 14);
    lblNewLabel_1_1.setFont(new Font("Arial", Font.BOLD, 14));
    contentPane.add(lblNewLabel_1_1);
    
    JLabel lblNewLabel_2 = new JLabel("Password");
    lblNewLabel_2.setBounds(168, 155, 69, 14);
    lblNewLabel_2.setFont(new Font("Arial", Font.BOLD, 14));
    contentPane.add(lblNewLabel_2);
    
    JLabel lblNewLabel_3 = new JLabel("E - mail");
    lblNewLabel_3.setBounds(168, 185, 69, 14);
    lblNewLabel_3.setFont(new Font("Arial", Font.BOLD, 14));
    contentPane.add(lblNewLabel_3);
    
    textField = new JTextField();
    textField.setBounds(261, 59, 163, 20);
    contentPane.add(textField);
    textField.setColumns(10);
    
    textField_1 = new JTextField();
    textField_1.setBounds(261, 89, 163, 20);
    textField_1.setColumns(10);
    contentPane.add(textField_1);
    
    textField_2 = new JTextField();
    textField_2.setBounds(261, 121, 163, 20);
    textField_2.setColumns(10);
    contentPane.add(textField_2);
    
    textField_3 = new JTextField();
    textField_3.setBounds(261, 154, 163, 20);
    textField_3.setColumns(10);
    contentPane.add(textField_3);
    
    textField_4 = new JTextField();
    textField_4.setBounds(261, 185, 163, 20);
    textField_4.setColumns(10);
    contentPane.add(textField_4);
    
    JButton btnRegister = new JButton("Register");
    
    btnRegister.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
       
          String fname = textField.getText().trim();
          String lname = textField_1.getText().trim();
          String user = textField_2.getText().trim();
          String pass = textField_3.getText().trim();
          String email = textField_4.getText().trim();
          if (fname.isEmpty() || lname.isEmpty() || user.isEmpty() || pass.isEmpty() || email.isEmpty()) {
              JOptionPane.showMessageDialog(null, "Please fill in all the required fields.");
              return; 
          }

          try {
              String myPassword = "LwanWai1904@"; 
              Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo", "root", myPassword);
              String query = "INSERT INTO account (First_name, Last_name, Username, Password, Email) VALUES (?, ?, ?, ?, ?)";
              
              PreparedStatement pst = con.prepareStatement(query);
              pst.setString(1, fname);
              pst.setString(2, lname);
              pst.setString(3, user);
              pst.setString(4, pass);
              pst.setString(5, email);

              int result = pst.executeUpdate();
              if (result > 0) {
                  JOptionPane.showMessageDialog(null, "Registration Successful!");
                 
                  textField.setText("");
                  textField_1.setText("");
                  textField_2.setText("");
                  textField_3.setText("");
                  textField_4.setText("");
                  
                  setVisible(false);
                  LoginUI l = new LoginUI();
                  l.setVisible(true);
              }
              con.close();

          } catch (Exception ex) {
              ex.printStackTrace();
              JOptionPane.showMessageDialog(null, "Database Error: " + ex.getMessage());
          }
      }
    });
    
    btnRegister.setForeground(Color.WHITE);
    btnRegister.setFont(new Font("Arial", Font.BOLD, 14));
    btnRegister.setBackground(new Color(0, 0, 139));
    btnRegister.setBounds(248, 216, 107, 25);
    contentPane.add(btnRegister);
    
    JLabel lblNewLabel_4 = new JLabel("");
    lblNewLabel_4.setHorizontalAlignment(SwingConstants.CENTER);
    lblNewLabel_4.setIcon(new ImageIcon(SignupUI.class.getResource("/Icons/payroll 7.png")));
    lblNewLabel_4.setBounds(-13, -480, 832, 765);
    contentPane.add(lblNewLabel_4);
   
  }
}