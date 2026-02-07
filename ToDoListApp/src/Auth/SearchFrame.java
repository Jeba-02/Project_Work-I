 package Auth;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class SearchFrame extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField searchField;
    private JTextArea resultArea;

    public SearchFrame() {
        setTitle("Search");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // 🎨 Colors
        Color backgroundColor = new Color(10, 25, 74);   // Deep Blue
        Color foregroundColor = Color.WHITE;
        Color buttonColor = new Color(75, 110, 175);     // Soft Blue

        // 🔍 Top Panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(backgroundColor);

        searchField = new JTextField();
        searchField.setBackground(new Color(20, 40, 100));
        searchField.setForeground(foregroundColor);
        searchField.setCaretColor(foregroundColor);
        searchField.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JButton searchButton = new JButton("Search");
        searchButton.setBackground(buttonColor);
        searchButton.setForeground(foregroundColor);
        searchButton.setFocusPainted(false);

        topPanel.add(searchField, BorderLayout.CENTER);
        topPanel.add(searchButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // 📄 Result Area
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        resultArea.setBackground(backgroundColor);
        resultArea.setForeground(foregroundColor);
        resultArea.setCaretColor(foregroundColor);

        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.getViewport().setBackground(backgroundColor);
        add(scrollPane, BorderLayout.CENTER);

        // 🔎 Button Click
        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String query = searchField.getText().trim();
                performSearch(query);
            }
        });
    }

    // 🔍 Search Method using MySQL
    private void performSearch(String query) {
        if (query.isEmpty()) {
            resultArea.setText("Please enter a search term.");
            return;
        }

        try (Connection conn = DBconnect.connect()) {
            String sql = "SELECT title, description, due_date FROM tasks WHERE title LIKE ? OR description LIKE ? ORDER BY due_date ASC";
            PreparedStatement stmt = conn.prepareStatement(sql);
            String likeQuery = "%" + query + "%";
            stmt.setString(1, likeQuery);
            stmt.setString(2, likeQuery);

            ResultSet rs = stmt.executeQuery();
            StringBuilder results = new StringBuilder();

            while (rs.next()) {
                String title = rs.getString("title");
                String desc = rs.getString("description");
                Date dueDate = rs.getDate("due_date");

                results.append("- ").append(title);
                if (desc != null && !desc.isEmpty()) {
                    results.append(" | ").append(desc);
                }
                results.append(" (Due: ").append(dueDate).append(")\n");
            }

            if (results.length() == 0) {
                resultArea.setText("No results found for: " + query);
            } else {
                resultArea.setText(results.toString());
            }

        } catch (Exception e) {
            resultArea.setText("❌ Error while searching.");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SearchFrame().setVisible(true);
        });
    }
}
