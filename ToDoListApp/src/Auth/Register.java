package Auth;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Register extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JPasswordField txt_passwordc;
    private JTextField txt_fname;
    private JTextField txt_mname;
    private JTextField txt_username;
    private JPasswordField txt_password;
    private JTextField txt_lname;
    private JTextField txt_email;
    private JTextField txt_securityQuestion;
    private JTextField txt_securityAnswer;
    Connection connect = null;
    PreparedStatement pst = null;
    ResultSet rs = null;

    public Register() {
        setTitle("Register");
        initialize();
        connect = DBconnect.connect();
        setLocationRelativeTo(null);
    }

    public void initialize() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(150, 150, 900, 600);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JPanel panel_1 = new JPanel();
        panel_1.setLayout(null);
        panel_1.setBackground(Color.LIGHT_GRAY);
        panel_1.setBounds(212, 113, 416, 400); // Increased height for new field
        contentPane.add(panel_1);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        lblUsername.setBounds(22, 20, 96, 13);
        panel_1.add(lblUsername);

        txt_username = new JTextField();
        txt_username.setBounds(149, 14, 183, 25);
        panel_1.add(txt_username);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        lblEmail.setBounds(22, 50, 96, 13);
        panel_1.add(lblEmail);

        txt_email = new JTextField();
        txt_email.setBounds(149, 44, 183, 25);
        panel_1.add(txt_email);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        lblPassword.setBounds(22, 80, 96, 13);
        panel_1.add(lblPassword);

        txt_password = new JPasswordField();
        txt_password.setBounds(149, 74, 183, 25);
        panel_1.add(txt_password);

        JLabel lblConfirmPassword = new JLabel("Confirm Password:");
        lblConfirmPassword.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        lblConfirmPassword.setBounds(22, 110, 130, 13);
        panel_1.add(lblConfirmPassword);

        txt_passwordc = new JPasswordField();
        txt_passwordc.setBounds(149, 104, 183, 25);
        panel_1.add(txt_passwordc);

        JLabel lblFName = new JLabel("Firstname:");
        lblFName.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        lblFName.setBounds(22, 140, 96, 13);
        panel_1.add(lblFName);

        txt_fname = new JTextField();
        txt_fname.setBounds(149, 134, 183, 25);
        panel_1.add(txt_fname);

        JLabel lblMName = new JLabel("Middlename:");
        lblMName.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        lblMName.setBounds(22, 170, 96, 13);
        panel_1.add(lblMName);

        txt_mname = new JTextField();
        txt_mname.setBounds(149, 164, 183, 25);
        panel_1.add(txt_mname);

        JLabel lblLName = new JLabel("Lastname:");
        lblLName.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        lblLName.setBounds(22, 200, 96, 13);
        panel_1.add(lblLName);

        txt_lname = new JTextField();
        txt_lname.setBounds(149, 194, 183, 25);
        panel_1.add(txt_lname);

        JLabel lblSecQ = new JLabel("Security Question:");
        lblSecQ.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        lblSecQ.setBounds(22, 230, 130, 13);
        panel_1.add(lblSecQ);

        txt_securityQuestion = new JTextField();
        txt_securityQuestion.setBounds(149, 224, 183, 25);
        panel_1.add(txt_securityQuestion);

        JLabel lblSecA = new JLabel("Security Answer:");
        lblSecA.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        lblSecA.setBounds(22, 260, 130, 13);
        panel_1.add(lblSecA);

        txt_securityAnswer = new JTextField();
        txt_securityAnswer.setBounds(149, 254, 183, 25);
        panel_1.add(txt_securityAnswer);

        JButton btnRegister = new JButton("REGISTER");
        btnRegister.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        btnRegister.setBounds(241, 300, 113, 25);
        panel_1.add(btnRegister);

        JButton btnExit = new JButton("EXIT");
        btnExit.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        btnExit.setBounds(105, 300, 85, 25);
        panel_1.add(btnExit);

        btnRegister.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = txt_username.getText();
                String email = txt_email.getText();
                String pass = String.valueOf(txt_password.getPassword());
                String cpass = String.valueOf(txt_passwordc.getPassword());
                String fname = txt_fname.getText();
                String mname = txt_mname.getText();
                String lname = txt_lname.getText();
                String secQ = txt_securityQuestion.getText();
                String secA = txt_securityAnswer.getText();

                if (!pass.equals(cpass)) {
                    JOptionPane.showMessageDialog(null, "Passwords do not match.");
                    return;
                }

                String sql = "INSERT INTO users(username, first_name, middle_name, last_name, email, password, security_question, security_answer) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

                try {
                    pst = connect.prepareStatement(sql);
                    pst.setString(1, username);
                    pst.setString(2, fname);
                    pst.setString(3, mname);
                    pst.setString(4, lname);
                    pst.setString(5, email);
                    pst.setString(6, pass);
                    pst.setString(7, secQ);
                    pst.setString(8, secA);
                    pst.execute();
                    JOptionPane.showMessageDialog(null, "Registration complete!");
                } catch (SQLException e1) {
                    JOptionPane.showMessageDialog(null, "Error: " + e1.getMessage());
                }
            }
        });

        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                Login login = new Login();
                login.getFrame().setLocationRelativeTo(null);
                login.getFrame().setVisible(true);
            }
        });

        JLabel lblBackground = new JLabel("New label");
        lblBackground.setIcon(new ImageIcon("C:\\Users\\Rafeza Islam\\Desktop\\Background.png"));
        lblBackground.setBounds(10, 10, 876, 553);
        contentPane.add(lblBackground);
    }
}
