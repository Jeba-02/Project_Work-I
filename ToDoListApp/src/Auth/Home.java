package Auth;

import javax.swing.*;
import java.awt.*;

public class Home extends JFrame {

    private static final long serialVersionUID = 1L;

    public Home() {
        setTitle("Home Page");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null); 

        
        JLabel background = new JLabel(new ImageIcon("C:\\Users\\Rafeza Islam\\Downloads\\Background.png")); 
        background.setBounds(0, 0, 900, 600);
        getContentPane().add(background);

        
        JPanel overlayPanel = new JPanel();
        overlayPanel.setLayout(new BoxLayout(overlayPanel, BoxLayout.Y_AXIS));
        overlayPanel.setOpaque(false); 
        overlayPanel.setBounds(250, 150, 400, 300); 

        JLabel welcomeLabel = new JLabel("Welcome to Organiza");
        welcomeLabel.setFont(new Font("Segoe UI Black", Font.BOLD, 16));
        welcomeLabel.setForeground(Color.BLACK); 
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBackground(Color.LIGHT_GRAY);
        loginBtn.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        JButton registerBtn = new JButton("Register");
        registerBtn.setBackground(Color.LIGHT_GRAY);
        registerBtn.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));

        Dimension btnSize = new Dimension(200, 40);
        loginBtn.setMaximumSize(btnSize);
        registerBtn.setMaximumSize(btnSize);
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        loginBtn.addActionListener(e -> {
            new Login().setVisible(true);
            dispose();
        });

        registerBtn.addActionListener(e -> {
            new Register().setVisible(true);
            dispose();
        });

        overlayPanel.add(welcomeLabel);
        overlayPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        overlayPanel.add(loginBtn);
        overlayPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        overlayPanel.add(registerBtn);

        background.setLayout(null);         
        background.add(overlayPanel);        
        
        JLabel lblNewLabel = new JLabel("New label");
        lblNewLabel.setIcon(new ImageIcon("C:\\Users\\USER\\Downloads\\Background.png"));
        lblNewLabel.setBounds(10, 10, 866, 543);
        getContentPane().add(lblNewLabel);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Home();
    }
}
