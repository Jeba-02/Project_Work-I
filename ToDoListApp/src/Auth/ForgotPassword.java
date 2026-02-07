package Auth;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ForgotPassword extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
    private JTextField txt_username;
    private JTextField txt_securityQuestion;
    private JTextField txt_securityAnswer;
    private JPasswordField txt_newPassword;

    Connection connect = null;
    PreparedStatement pst = null;
    ResultSet rs = null;

    public ForgotPassword() {
        connect = DBconnect.connect();
        initialize();
    }

    public void initialize() {
        setTitle("Forgot Password");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(150, 150, 900, 600);

        contentPane = new JPanel();
        contentPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(176, 224, 230));
        panel.setBounds(10, 10, 416, 290);
        contentPane.add(panel);
        panel.setLayout(null);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(20, 20, 120, 25);
        panel.add(lblUsername);

        txt_username = new JTextField();
        txt_username.setBounds(160, 20, 200, 25);
        panel.add(txt_username);

        JLabel lblSecQ = new JLabel("Security Question:");
        lblSecQ.setBounds(20, 60, 120, 25);
        panel.add(lblSecQ);

        txt_securityQuestion = new JTextField();
        txt_securityQuestion.setBounds(160, 60, 200, 25);
        txt_securityQuestion.setEditable(false);
        panel.add(txt_securityQuestion);

        JLabel lblSecA = new JLabel("Answer:");
        lblSecA.setBounds(20, 100, 120, 25);
        panel.add(lblSecA);

        txt_securityAnswer = new JTextField();
        txt_securityAnswer.setBounds(160, 100, 200, 25);
        panel.add(txt_securityAnswer);

        JButton btnFetchQuestion = new JButton("Fetch Question");
        btnFetchQuestion.setBounds(160, 140, 150, 25);
        btnFetchQuestion.addActionListener(e -> fetchSecurityQuestion());
        panel.add(btnFetchQuestion);

        JLabel lblNewPass = new JLabel("New Password:");
        lblNewPass.setBounds(20, 180, 120, 25);
        panel.add(lblNewPass);

        txt_newPassword = new JPasswordField();
        txt_newPassword.setBounds(160, 180, 200, 25);
        panel.add(txt_newPassword);

        JButton btnReset = new JButton("Reset Password");
        btnReset.setBounds(160, 220, 150, 25);
        btnReset.addActionListener(e -> resetPassword());
        panel.add(btnReset);

        JButton btnBack = new JButton("Back to Login");
        btnBack.setBounds(160, 255, 150, 25);
        btnBack.addActionListener(e -> {
            dispose();
            Login login = new Login();
            login.getFrame().setLocationRelativeTo(null);
            login.getFrame().setVisible(true);
        });
        panel.add(btnBack);
    }

    private void fetchSecurityQuestion() {
        String username = txt_username.getText().trim();
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter your username.");
            return;
        }

        try {
            String sql = "SELECT security_question FROM users WHERE username=?";
            pst = connect.prepareStatement(sql);
            pst.setString(1, username);
            rs = pst.executeQuery();

            if (rs.next()) {
                txt_securityQuestion.setText(rs.getString("security_question"));
            } else {
                JOptionPane.showMessageDialog(null, "Username not found.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    private void resetPassword() {
        String username = txt_username.getText().trim();
        String answer = txt_securityAnswer.getText().trim();
        String newPassword = String.valueOf(txt_newPassword.getPassword());

        if (username.isEmpty() || answer.isEmpty() || newPassword.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill in all fields.");
            return;
        }

        try {
            String checkSql = "SELECT * FROM users WHERE username=? AND security_answer=?";
            pst = connect.prepareStatement(checkSql);
            pst.setString(1, username);
            pst.setString(2, answer);
            rs = pst.executeQuery();

            if (rs.next()) {
                String updateSql = "UPDATE users SET password=? WHERE username=?";
                pst = connect.prepareStatement(updateSql);
                pst.setString(1, newPassword);
                pst.setString(2, username);
                pst.executeUpdate();

                JOptionPane.showMessageDialog(null, "Password updated successfully!");
                dispose();
                Login login = new Login();
                login.getFrame().setLocationRelativeTo(null);
                login.getFrame().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Incorrect security answer.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
}
