
import java.awt.*;
import javax.swing.*;
import java.sql.*;

public class FrameLogin extends JFrame {
    public FrameLogin() {
        try {
            DbConnection.initDB();
        } catch (Exception e) {
            e.printStackTrace();
        }

        JPanel bluePanel = new JPanel();
        bluePanel.setBackground(Color.blue);
        bluePanel.setPreferredSize(new Dimension(300, 150));
        bluePanel.setLayout(new GridLayout(6, 1, 10, 10));
        JPanel wrapper = new JPanel();
        wrapper.add(bluePanel);
        this.add(wrapper, BorderLayout.CENTER);
        JLabel label = new JLabel("email");
        label.setForeground(Color.white);
        JTextField emailField = new JTextField();
        JLabel label1 = new JLabel("password");
        label1.setForeground(Color.white);
        JPasswordField passField = new JPasswordField();
        JButton loginBtn = new JButton("Login");
        bluePanel.add(label);
        bluePanel.add(emailField);
        bluePanel.add(label1);
        bluePanel.add(passField);
        bluePanel.add(loginBtn);
        this.setTitle("job portal system");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(400, 400);
        this.setResizable(false);
        this.getContentPane().setBackground(Color.white);
        this.setLocationRelativeTo(null);
        loginBtn.addActionListener(e -> {
            String password = new String(passField.getPassword());
            String email = emailField.getText();
            try {
                Connection conn = DbConnection.getConnection();
                String sql = "SELECT * FROM users WHERE email=? AND password=?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, email);
                ps.setString(2, password);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    String role = rs.getString("role");
                    conn.close();
                    this.dispose();

                    if (role.equals("employer")) {
                        new EmployerDashboard().setVisible(true);
                    } else {
                        new SeekerDashboard().setVisible(true);
                    }
                } else {
                    conn.close();
                    JOptionPane.showMessageDialog(this, "Wrong email or password!");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        JButton registerBtn = new JButton("Register");
        bluePanel.add(registerBtn);
        registerBtn.addActionListener(e -> {
            this.dispose();
            new RegisterFrame().setVisible(true);
        });
    }

    public static void main(String[] args) {
        new FrameLogin().setVisible(true);
    }
}