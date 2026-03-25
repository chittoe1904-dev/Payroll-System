package Default_Package;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame {
    private static final long serialVersionUID = 1L;
    JProgressBar bar;
    JLabel title, loading, version;
    JLabel logo;
    
    private int roleFromLogin;
   
    private String userFromLogin;

    
    public Splash(int role, String user) {
        this.roleFromLogin = role;
        this.userFromLogin = user; // Store username from login

        setTitle("Payroll System");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(null);

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(40, 120, 200);
                Color color2 = new Color(0, 50, 150);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setBounds(0, 0, 600, 400);
        panel.setLayout(null);
        setContentPane(panel);

        title = new JLabel("PAYROLL SYSTEM", SwingConstants.CENTER);
        title.setBounds(100, 40, 400, 50);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        panel.add(title);

        logo = new JLabel(UIManager.getIcon("OptionPane.informationIcon"));
        logo.setBounds(260, 100, 64, 64);
        panel.add(logo);

        loading = new JLabel("Loading, Please Wait...", SwingConstants.CENTER);
        loading.setBounds(150, 200, 300, 30);
        loading.setForeground(Color.WHITE);
        panel.add(loading);

        bar = new JProgressBar();
        bar.setBounds(150, 240, 300, 25);
        bar.setForeground(Color.GREEN);
        bar.setStringPainted(true);
        panel.add(bar);

        version = new JLabel("Version 1.0", SwingConstants.CENTER);
        version.setBounds(260, 300, 100, 30);
        version.setForeground(Color.WHITE);
        panel.add(version);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        
        new Thread(() -> {
            try {
                for (int i = 0; i <= 100; i++) {
                    Thread.sleep(30); 
                    bar.setValue(i);
                }
                setVisible(false);
                
                //Dashboard with role and user 
                new Dashboard(roleFromLogin, userFromLogin).setVisible(true);
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    public static void main(String[] args) {
        // Test for (Role 1, Username "Admin")
        new Splash(1, "Admin");
    }
}