
package Auth;
import java.sql.*;
import Auth.DBconnect;
import javax.swing.*;
import java.awt.*;

@SuppressWarnings("unused")
public class UpcomingFrame extends JFrame {
    private static final long serialVersionUID = 1L;

    public UpcomingFrame(String loggedInUsername) {
        setTitle("Upcoming Events");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); 
        setLayout(new BorderLayout());

        // 🎨 Custom Colors
        Color bgColor = new Color(0, 0, 64);   // Deep blue background
        Color fgColor = Color.WHITE;          // White text

        // 🔖 Top Label
        JLabel label = new JLabel("Upcoming Events Panel", JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(fgColor);
        label.setOpaque(true);
        label.setBackground(bgColor);
        label.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(label, BorderLayout.NORTH);

        // 📝 Text Area
        JTextArea upcomingList = new JTextArea();
        upcomingList.setEditable(false);
        upcomingList.setFont(new Font("Monospaced", Font.PLAIN, 14));
        upcomingList.setBackground(bgColor);
        upcomingList.setForeground(fgColor);
        upcomingList.setCaretColor(fgColor);

        try (Connection conn = DBconnect.connect()) {
            String sql = "SELECT title, due_date FROM tasks WHERE username = ? AND due_date > CURDATE() AND status = 'active' ORDER BY due_date ASC";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, loggedInUsername);
            ResultSet rs = stmt.executeQuery();

            StringBuilder sb = new StringBuilder();
            while (rs.next()) {
                String title = rs.getString("title");
                Date date = rs.getDate("due_date");
                sb.append("- ").append(title).append(": ").append(date.toString()).append("\n");
            }

            if (sb.length() == 0) {
                sb.append("No upcoming events found.");
            }

            upcomingList.setText(sb.toString());
        } catch (SQLException e) {
            upcomingList.setText("Error loading upcoming events.");
            e.printStackTrace();
        }


        JScrollPane scrollPane = new JScrollPane(upcomingList);
        scrollPane.getViewport().setBackground(bgColor);
        add(scrollPane, BorderLayout.CENTER);

        // 🖼️ Frame Background
        getContentPane().setBackground(bgColor);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new UpcomingFrame(null).setVisible(true);
        });
    }
}

