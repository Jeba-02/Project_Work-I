 package Auth;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class SettingsFrame extends JFrame {
    private static final long serialVersionUID = 1L;
    @SuppressWarnings("unused")
	private String username;

    public SettingsFrame(String username) {
        this.username = username;
        setTitle("Settings");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Colors
        Color deepBlue = new Color(10, 30, 90);
        Color white = Color.WHITE;
        Color buttonBlue = new Color(75, 110, 175);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(deepBlue);

        // Profile Label
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setForeground(white);

        JLabel nameValue = new JLabel();
        nameValue.setForeground(white);
        JLabel emailValue = new JLabel();
        emailValue.setForeground(white);
        JLabel userValue = new JLabel(username);
        userValue.setForeground(white);

        // Theme
        JLabel themeLabel = new JLabel("Theme:");
        themeLabel.setForeground(white);
        JComboBox<String> themeCombo = new JComboBox<>(new String[]{"white", "Dark"});
        themeCombo.setBackground(deepBlue);
        themeCombo.setForeground(white);
        themeCombo.setFocusable(false);

        // Notification
        JLabel notifLabel = new JLabel("Notifications:");
        notifLabel.setForeground(white);
        JCheckBox notifBox = new JCheckBox("Enable");
        notifBox.setBackground(deepBlue);
        notifBox.setForeground(white);
        notifBox.setFocusable(false);

        // Save Button
        JButton saveBtn = new JButton("Save Settings");
        saveBtn.setBackground(buttonBlue);
        saveBtn.setForeground(white);
        saveBtn.setFocusPainted(false);

        // Load user info & settings from DB
        try (Connection conn = DBconnect.connect()) {
            // 1️⃣ Load profile info
            String profileSQL = "SELECT full_name, email FROM users WHERE username = ?";
            PreparedStatement profileStmt = conn.prepareStatement(profileSQL);
            profileStmt.setString(1, username);
            ResultSet profileRS = profileStmt.executeQuery();
            if (profileRS.next()) {
                nameValue.setText(profileRS.getString("full_name"));
                emailValue.setText(profileRS.getString("email"));
            }

            // 2️⃣ Load user settings
            String settingSQL = "SELECT theme, notifications_enabled FROM user_settings WHERE username = ?";
            PreparedStatement settingStmt = conn.prepareStatement(settingSQL);
            settingStmt.setString(1, username);
            ResultSet settingRS = settingStmt.executeQuery();
            if (settingRS.next()) {
                themeCombo.setSelectedItem(settingRS.getString("theme"));
                notifBox.setSelected(settingRS.getBoolean("notifications_enabled"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Add all to panel
        panel.add(usernameLabel);  panel.add(userValue);
        panel.add(themeLabel);     panel.add(themeCombo);
        panel.add(notifLabel);     panel.add(notifBox);
        panel.add(new JLabel());   panel.add(saveBtn);

        // Save action
        saveBtn.addActionListener(e -> {
            String theme = (String) themeCombo.getSelectedItem();
            boolean notif = notifBox.isSelected();

            try (Connection conn = DBconnect.connect()) {
                String sql = "INSERT INTO user_settings (username, theme, notifications_enabled) VALUES (?, ?, ?) " +
                             "ON DUPLICATE KEY UPDATE theme = VALUES(theme), notifications_enabled = VALUES(notifications_enabled)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, username);
                stmt.setString(2, theme);
                stmt.setBoolean(3, notif);
                stmt.executeUpdate();

                JOptionPane.showMessageDialog(this,
                        "✅ Settings saved:\n• Theme: " + theme + "\n• Notifications: " + (notif ? "Enabled" : "Disabled"),
                        "Settings", JOptionPane.INFORMATION_MESSAGE);
            } catch (SQLException ex) {
                ex.printStackTrace();
               JOptionPane.showMessageDialog(this, "❌ Failed to save settings.", "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        setContentPane(panel);
        getContentPane().setBackground(deepBlue);
    }

    // For Testing only
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SettingsFrame("guest").setVisible(true));
    }
}
