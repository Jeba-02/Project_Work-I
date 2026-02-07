package Auth;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Font;

public class CRUD extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    public static JLabel lbl_message = new JLabel();

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                CRUD frame = new CRUD();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public CRUD() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(150, 150, 900, 600);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        lbl_message.setText("WELCOME");
        lbl_message.setFont(new Font("Tahoma", Font.BOLD, 20));
        lbl_message.setBounds(10, 35, 566, 47);
        contentPane.add(lbl_message);
    }
}