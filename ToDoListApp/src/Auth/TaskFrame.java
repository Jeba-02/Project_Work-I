 package Auth;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.toedter.calendar.JDateChooser;

public class TaskFrame extends JFrame {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String username;
    private DefaultListModel<String> taskModel;
    private DefaultListModel<String> completedModel;
    private JList<String> taskList;
    private JList<String> completedList;
    private JTextField taskField;

    public TaskFrame(String loggedInUsername) {
        this.username = loggedInUsername; // ✅ fix assignment

        setTitle("Task Manager");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        Color deepBlue = new Color(10, 25, 50);
        Color buttonBlue = new Color(30, 144, 255);
        Font font = new Font("Arial", Font.PLAIN, 14);

        // 🔹 Top input panel
        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.setBackground(deepBlue);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        taskField = new JTextField();
        taskField.setFont(font);
        taskField.setBackground(Color.WHITE);
        taskField.setForeground(Color.BLACK);

        JDateChooser dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("yyyy-MM-dd");
        dateChooser.setFont(font);
        dateChooser.setDate(new Date()); // default to today

        JButton addButton = new JButton("Add Task");
        addButton.setBackground(buttonBlue);
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setFont(font);

        JPanel inputGroup = new JPanel(new BorderLayout(5, 5));
        inputGroup.add(taskField, BorderLayout.CENTER);
        inputGroup.add(dateChooser, BorderLayout.EAST);

        topPanel.add(inputGroup, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);

        // 🔹 Main panel
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(deepBlue);

        taskModel = new DefaultListModel<>();
        taskList = new JList<>(taskModel);
        taskList.setFont(font);
        JScrollPane taskScrollPane = new JScrollPane(taskList);
        JPanel activePanel = new JPanel(new BorderLayout());
        activePanel.setBackground(deepBlue);
        JLabel activeLabel = new JLabel("Active Tasks", SwingConstants.CENTER);
        activeLabel.setForeground(Color.WHITE);
        activeLabel.setFont(font);
        activePanel.add(activeLabel, BorderLayout.NORTH);
        activePanel.add(taskScrollPane, BorderLayout.CENTER);

        completedModel = new DefaultListModel<>();
        completedList = new JList<>(completedModel);
        completedList.setFont(font);
        JScrollPane completedScrollPane = new JScrollPane(completedList);
        JPanel completedPanel = new JPanel(new BorderLayout());
        completedPanel.setBackground(deepBlue);
        JLabel completedLabel = new JLabel("Completed Tasks", SwingConstants.CENTER);
        completedLabel.setForeground(Color.WHITE);
        completedLabel.setFont(font);
        completedPanel.add(completedLabel, BorderLayout.NORTH);
        completedPanel.add(completedScrollPane, BorderLayout.CENTER);

        mainPanel.add(activePanel);
        mainPanel.add(completedPanel);

        // ➕ Add Task Action
        addButton.addActionListener(e -> {
            String task = taskField.getText().trim();
            Date selectedDate = dateChooser.getDate();

            if (!task.isEmpty() && selectedDate != null) {
                try (Connection conn = DBconnect.connect()) {
                    String sql = "INSERT INTO tasks (username, title, description, due_date, status, created_at) VALUES (?, ?, ?, ?, 'active', NOW())";
                    PreparedStatement stmt = conn.prepareStatement(sql);
                    stmt.setString(1, username);
                    stmt.setString(2, task);
                    stmt.setString(3, ""); // description (empty for now)
                    stmt.setDate(4, new java.sql.Date(selectedDate.getTime()));
                    stmt.executeUpdate();

                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    taskModel.addElement(task + " (Due: " + sdf.format(selectedDate) + ")");
                    taskField.setText("");
                    dateChooser.setDate(new Date()); // reset to today
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "Failed to save task to database.");
                    ex.printStackTrace();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please enter task and select date.");
            }
        });

        // ✅ Double-click to mark as complete
        taskList.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int index = taskList.locationToIndex(e.getPoint());
                    if (index != -1) {
                        String completedTask = taskModel.remove(index);
                        completedModel.addElement(completedTask);
                        // Optional: update DB status to 'completed'
                    }
                }
            }
        });

        add(topPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
        setVisible(true);
    }
}
