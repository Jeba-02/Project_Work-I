
package Auth;

import javax.swing.*;
import java.awt.*;

public class UserProfile extends JFrame {

    private static final long serialVersionUID = 1L;

    public UserProfile(String fullName, String email, String username) {
        setTitle("User Profile");
        setBounds(150, 150, 900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Set the background color of the entire frame (content pane)
        getContentPane().setBackground(new Color(0, 51, 102)); // Deep blue color
        getContentPane().setLayout(null);

        // Panel for user info with transparent background
        JPanel panel = new JPanel();
        panel.setBackground(new Color(0, 51, 102, 200)); // Deep blue with some transparency
        panel.setBounds(240, 141, 394, 301);
        panel.setLayout(null);
        getContentPane().add(panel);

        JLabel lblTitle = new JLabel("Profile");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBounds(158, 10, 100, 25);
        panel.add(lblTitle);

        JLabel lblName = new JLabel("Full Name: " + fullName);
        lblName.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        lblName.setForeground(Color.WHITE);
        lblName.setBounds(106, 63, 278, 13);
        panel.add(lblName);

        JLabel lblUsername = new JLabel("Username: " + username);
        lblUsername.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        lblUsername.setForeground(Color.WHITE);
        lblUsername.setBounds(105, 98, 279, 13);
        panel.add(lblUsername);

        JLabel lblEmail = new JLabel("Email: " + email);
        lblEmail.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        lblEmail.setForeground(Color.WHITE);
        lblEmail.setBounds(105, 136, 279, 13);
        panel.add(lblEmail);
    }
}
