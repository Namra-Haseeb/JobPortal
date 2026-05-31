import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class SeekerDashboard extends JFrame {
    public SeekerDashboard() {

        try {
            DbConnection.initDB();
        } catch (Exception e) {
            e.printStackTrace();
        }

        this.setBackground(Color.white);
        this.setResizable(false);
        this.setSize(400, 600);

        JPanel panel = new JPanel();
        panel.setBackground(Color.blue);
        panel.setPreferredSize(new Dimension(250, 300));
        panel.setLayout(new BorderLayout());
        JLabel joblabel = new JLabel();
        joblabel.setText("Available Jobs");
        panel.add(joblabel, BorderLayout.NORTH);
        JTextArea jobArea = new JTextArea();
        jobArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(jobArea); // jobArea inside scroll!
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(jobArea, BorderLayout.CENTER);
        JPanel panelbottom = new JPanel();
        panelbottom.setBackground(Color.blue);
        panelbottom.setPreferredSize(new Dimension(400, 80));
        panelbottom.setLayout(new FlowLayout());
        JLabel idlabel = new JLabel();
        idlabel.setText("Job ID");
        JTextField idfield = new JTextField();
        panelbottom.add(idlabel);
        panelbottom.add(idfield);
        JButton jobbtm = new JButton("Load Job");
        JButton applybtm = new JButton("Apply ");
        panelbottom.add(jobbtm);
        panelbottom.add(applybtm);
        this.add(panel, BorderLayout.CENTER);
        this.add(panelbottom, BorderLayout.SOUTH);

        jobbtm.addActionListener(e -> {
            jobArea.setText("");
            try {
                Connection conn = DbConnection.getConnection();
                String sql = "SELECT * FROM jobs";
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    jobArea.append("ID: " + rs.getInt("id") + "\n");
                    jobArea.append("Title: " + rs.getString("title") + "\n");
                    jobArea.append("Company: " + rs.getString("company") + "\n");
                    jobArea.append("location:" + rs.getString("location") + "\n");
                    jobArea.append("Salary:" + rs.getString("salary") + "\n");
                    jobArea.append("Description:" + rs.getString("description") + "\n");
                }
                conn.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        applybtm.addActionListener(e -> {

            String jobId = idfield.getText().trim();

            // Check empty field
            if (jobId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Job ID");
                return;
            }

            try {
                int id = Integer.parseInt(jobId);

                Connection conn = DbConnection.getConnection();

                String sql = "INSERT INTO applications (job_id, seeker_id) VALUES (?, ?)";

                PreparedStatement ps = conn.prepareStatement(sql);

                ps.setInt(1, id);
                ps.setInt(2, 1);

                ps.executeUpdate();
                conn.close();

                JOptionPane.showMessageDialog(this, "Applied Successfully!");

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this, "Job ID must be a number");

            } catch (Exception ex) {

                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database Error");

            }
        });
    }

    public static void main(String[] args) {
        new SeekerDashboard().setVisible(true);

    }
}