 package Auth;

import javax.swing.*;
import java.awt.*;

@SuppressWarnings("serial")
public class Dashboard extends JFrame {

    private String loggedInUsername = "guest";

    public Dashboard(String fullName, String email, String username) {
        this.loggedInUsername = username;

        setTitle("Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Welcome Label at top
        JLabel lblWelcome = new JLabel("Welcome, " + fullName);
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblWelcome.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 0));
        add(lblWelcome, BorderLayout.NORTH);

        // Sidebar with buttons using GridLayout
        JPanel sidebar = new JPanel(new GridLayout(8, 1, 5, 5));
        sidebar.setPreferredSize(new Dimension(180, 0));
        sidebar.setBackground(new Color(30, 30, 60));
        sidebar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] buttons = {
            "Search", "Task", "Upcoming", "Today", "Calendar", "New List", "Settings", "Sign Out"
        };

        for (String name : buttons) {
            JButton btn = new JButton(name);
            btn.setFocusPainted(false);
            btn.setBackground(new Color(70, 130, 180));
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.setBorder(BorderFactory.createLineBorder(new Color(100, 149, 237)));

            btn.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    btn.setBackground(new Color(100, 149, 237));
                }

                public void mouseExited(java.awt.event.MouseEvent evt) {
                    btn.setBackground(new Color(70, 130, 180));
                }
            });

            btn.addActionListener(e -> {
                switch (name) {
                    case "Search":
                        new SearchFrame().setVisible(true);
                        break;
                    case "Task":
                        new TaskFrame(loggedInUsername).setVisible(true);
                        break;
                    case "Upcoming":
                        new UpcomingFrame(loggedInUsername).setVisible(true);
                        break;
                    case "Today":
                        new TodayFrame(loggedInUsername).setVisible(true);
                        break;
                    case "Calendar":
                        new CalendarFrame(loggedInUsername).setVisible(true);
                        break;
                    case "New List":
                        new NewListFrame(loggedInUsername).setVisible(true);
                        break;
                    case "Settings":
                        new SettingsFrame(loggedInUsername).setVisible(true);
                        break;
                    case "Sign Out":
                        dispose();
                        new Login().setVisible(true);
                        break;
                }
            });

            sidebar.add(btn);
        }

        // Main content panel placeholder
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(140, 140, 140));

        add(sidebar, BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Dashboard dash = new Dashboard("John Doe", "john.doe@example.com", "john_doe");
            dash.setVisible(true);
        });
    }
}
