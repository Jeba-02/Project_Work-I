package Auth;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login {

    private JFrame frmLogin;
    private JTextField txt_username;
    private JPasswordField txt_password;
    protected JFrame frmUserlogin;

    Connection connect = null;
    PreparedStatement pst = null;
    ResultSet rs = null;

    public Login() {
    	  frmUserlogin = frmLogin = new JFrame();
        frmLogin.setTitle("Login");
        initialize();
        connect = DBconnect.connect();
        frmLogin.setLocationRelativeTo(null);

    }

    private void initialize() {
        frmLogin.getContentPane().setBackground(new Color(240, 255, 255));
        frmLogin.setBounds(150, 150, 900, 600);

        frmLogin.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frmLogin.getContentPane().setLayout(null);

        JPanel panel = new JPanel();
        panel.setBackground(Color.LIGHT_GRAY);
        panel.setBounds(213, 167, 385, 239);
        frmLogin.getContentPane().add(panel);
        panel.setLayout(null);

        JLabel lblNewLabel = new JLabel("Username:");
        lblNewLabel.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        lblNewLabel.setBounds(45, 53, 96, 13);
        panel.add(lblNewLabel);

        txt_username = new JTextField();
        txt_username.setBounds(135, 48, 183, 25);
        panel.add(txt_username);
        txt_username.setColumns(10);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        lblPassword.setBounds(45, 88, 96, 13);
        panel.add(lblPassword);

        txt_password = new JPasswordField();
        txt_password.setBounds(135, 83, 183, 25);
        panel.add(txt_password);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBackground(Color.LIGHT_GRAY);
        btnLogin.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        btnLogin.setForeground(Color.BLACK);
        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = txt_username.getText();
                String passString = new String(txt_password.getPassword());

                try {
                    String sql = "SELECT * FROM users WHERE username=? AND password=?";
                    pst = connect.prepareStatement(sql);
                    pst.setString(1, username);
                    pst.setString(2, passString);
                    rs = pst.executeQuery();

                    if (!rs.next()) {
                        JOptionPane.showMessageDialog(null, "Invalid username and password");
                    } else {
                    	String fullName = rs.getString("first_name") + " " + rs.getString("middle_name") + " " + rs.getString("last_name");
                    	String email = rs.getString("email");
                    	String usernameFromDB = rs.getString("username");

                    	JOptionPane.showMessageDialog(null, "Login Successful");

                    	frmLogin.dispose();
                    	Dashboard dashboard = new Dashboard(fullName, email, usernameFromDB);
                    	dashboard.setVisible(true);


                    }
                } catch (SQLException e1) {
                    JOptionPane.showMessageDialog(null, e1);
                }
            }
        });
        btnLogin.setBounds(225, 130, 85, 21);
        panel.add(btnLogin);

        JButton btnRegister = new JButton("Register");
        btnRegister.setBackground(Color.LIGHT_GRAY);
        btnRegister.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        btnRegister.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	frmLogin.dispose();
                Register form = new Register();
                form.setLocationRelativeTo(null);
                form.setVisible(true);
            }
        });
        btnRegister.setBounds(87, 130, 106, 21);
        panel.add(btnRegister);

        JLabel lblForgotPassword = new JLabel("<HTML><U>Forgot Username / Password?</U></HTML>");
        lblForgotPassword.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        lblForgotPassword.setForeground(Color.BLACK);
        lblForgotPassword.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        lblForgotPassword.setBounds(112, 161, 200, 20);
        lblForgotPassword.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                ForgotPassword fp = new ForgotPassword();
                fp.setLocationRelativeTo(null);
                fp.setVisible(true);
                frmLogin.dispose();
            }
        });
        panel.add(lblForgotPassword);
        
        JLabel lblNewLabel_1 = new JLabel("New label");
        lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\Rafeza Islam\\Desktop\\Background.png"));
        lblNewLabel_1.setBounds(10, 10, 866, 543);
        frmLogin.getContentPane().add(lblNewLabel_1);
    }

    public JFrame getFrame() {
        return frmLogin;
    }

    
    public void setVisible(boolean b){
    	frmLogin.setVisible(b);
    }
}

