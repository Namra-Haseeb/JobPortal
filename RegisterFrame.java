
import java.awt.*;
import javax.swing.*;
import java.sql.*;

public class RegisterFrame extends JFrame {
    public RegisterFrame()

    {

        this.setTitle("Register Frame");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(400, 400);
        this.setResizable(false);
        JPanel bluePanel1 = new JPanel();
        bluePanel1.setBackground(Color.blue);
        bluePanel1.setPreferredSize(new Dimension(300, 250));
        this.add(bluePanel1);
        bluePanel1.setLayout(new GridLayout(9, 1, 10, 10));
        JPanel wrapper = new JPanel(); // white background by default
        wrapper.add(bluePanel1);
        this.add(wrapper, BorderLayout.CENTER);
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JPasswordField passField = new JPasswordField();
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setForeground(Color.white);
        bluePanel1.add(emailLabel);
        bluePanel1.add(emailField);
        JLabel nameLabel = new JLabel("name:");
        nameLabel.setForeground(Color.white);
        bluePanel1.add(nameLabel);
        bluePanel1.add(nameField);
        JLabel passLabel = new JLabel("password:");
        passLabel.setForeground(Color.white);
        bluePanel1.add(passLabel);
        bluePanel1.add(passField);
        String[] roles = { "seeker", "employer" };
        JComboBox roleCombo = new JComboBox(roles);

        JButton registerBtn = new JButton("Register");
        registerBtn.addActionListener(e -> {
            String name = nameField.getText();
            String email = emailField.getText();

            try {
                Connection conn = DbConnection.getConnection();
                String sql = "INSERT INTO users (name, email, password, role) VALUES (?, ?, ?, ?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, new String(passField.getPassword()));
                ps.setString(4, roleCombo.getSelectedItem().toString());
                ps.executeUpdate();
                conn.close();
                JOptionPane.showMessageDialog(this, "Registered Successfully!");
                this.dispose();
                new FrameLogin().setVisible(true);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(e -> {
            this.dispose();
            new FrameLogin().setVisible(true);
        });
        bluePanel1.add(roleCombo);
        bluePanel1.add(registerBtn);
        bluePanel1.add(backBtn);
    }

    public static void main(String[] args) {
        new RegisterFrame().setVisible(true);
    }
}
