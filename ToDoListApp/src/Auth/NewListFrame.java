 package Auth;
import java.sql.*;
import Auth.DBconnect;


import javax.swing.*;
import java.awt.*;

@SuppressWarnings("unused")
public class NewListFrame extends JFrame {
    private static final long serialVersionUID = 1L;

    public NewListFrame(String loggedInUsername) {
        setTitle("New List");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // 🎨 Deep Blue Colors
        Color bgColor = new Color(0, 0, 64);          // Deep blue background
        Color fieldBg = new Color(20, 20, 80);        // Input field dark blue
        Color btnColor = new Color(75, 110, 175);     // Soft blue for button
        Color fgColor = Color.WHITE;

        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(bgColor);

        JLabel nameLabel = new JLabel("List Name:");
        nameLabel.setForeground(fgColor);
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JTextField nameField = new JTextField();
        nameField.setBackground(fieldBg);
        nameField.setForeground(fgColor);
        nameField.setCaretColor(fgColor);
        nameField.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton createBtn = new JButton("Create List");
        createBtn.setBackground(btnColor);
        createBtn.setForeground(fgColor);
        createBtn.setFocusPainted(false);
        createBtn.setFont(new Font("Arial", Font.BOLD, 14));

        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(new JLabel());  // For grid alignment
        panel.add(createBtn);

        // Apply background to full content pane
        getContentPane().setBackground(bgColor);
        setContentPane(panel);

        createBtn.addActionListener(e -> {
            String listName = nameField.getText().trim();
            if (listName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a list name.", "Error", JOptionPane.ERROR_MESSAGE);
            } else { 
            	try (Connection conn = DBconnect.connect()) {
            	    String sql = "INSERT INTO new_lists (username, list_name) VALUES (?, ?)";
            	    PreparedStatement stmt = conn.prepareStatement(sql);
            	    stmt.setString(1, "guest"); // Replace "guest" with logged-in username
            	    stmt.setString(2, listName);
            	    stmt.executeUpdate();

            	    JOptionPane.showMessageDialog(this, "New list '" + listName + "' created!", "Success", JOptionPane.INFORMATION_MESSAGE);
            	    nameField.setText("");

            	} catch (SQLException ex) {
            	    ex.printStackTrace();
            	    JOptionPane.showMessageDialog(this, "Failed to create list.", "Database Error", JOptionPane.ERROR_MESSAGE);
            	}

                nameField.setText("");
            }
        });
    }
}

