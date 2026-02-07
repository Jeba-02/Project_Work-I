
package Auth;
import java.sql.*;
import Auth.DBconnect;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@SuppressWarnings("unused")
public class TodayFrame extends JFrame {
    private static final long serialVersionUID = 1L;

    public TodayFrame(String loggedInUsername) {
        setTitle("Today");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // 🎨 Colors
        Color bgColor = new Color(0, 0, 64);         // Deep blue background
        Color fgColor = Color.WHITE;                // White text

        // 📅 Date Header
        LocalDate today = LocalDate.now();
        String formattedDate = today.format(DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy"));

        JLabel dateLabel = new JLabel("Today is: " + formattedDate, JLabel.CENTER);
        dateLabel.setFont(new Font("Arial", Font.BOLD, 18));
        dateLabel.setForeground(fgColor);
        dateLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        dateLabel.setOpaque(true);
        dateLabel.setBackground(bgColor);
        add(dateLabel, BorderLayout.NORTH);

        // 📝 Today's Tasks
        JTextArea taskArea = new JTextArea();
        taskArea.setEditable(false);
        taskArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        try (Connection conn = DBconnect.connect()) {
            String sql = "SELECT title, due_date FROM tasks WHERE username = ? AND due_date = CURDATE() AND status = 'active'";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, loggedInUsername); // ✅ make sure this is passed from Dashboard
            ResultSet rs = stmt.executeQuery();

            StringBuilder sb = new StringBuilder();
            while (rs.next()) {
                String title = rs.getString("title");
                Date date = rs.getDate("due_date");
                sb.append("- ").append(title).append(" (").append(date.toString()).append(")\n");
            }

            if (sb.length() == 0) {
                sb.append("No tasks scheduled for today.");
            }

            taskArea.setText(sb.toString());
        } catch (SQLException e) {
            taskArea.setText("Error loading today's tasks.");
            e.printStackTrace();
        }


        taskArea.setBackground(bgColor);
        taskArea.setForeground(fgColor);
        taskArea.setCaretColor(fgColor);

        JScrollPane scrollPane = new JScrollPane(taskArea);
        scrollPane.getViewport().setBackground(bgColor); 
        add(scrollPane, BorderLayout.CENTER);

        getContentPane().setBackground(bgColor);
    }
}

