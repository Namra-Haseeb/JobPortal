import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.swing.*;

public class EmployerDashboard extends JFrame {
    public EmployerDashboard() {

        try {
            DbConnection.initDB();
        } catch (Exception e) {
            e.printStackTrace();
        }

        this.setBackground(Color.white);
        this.setSize(400, 600);
        this.setTitle("Employer Dashboard");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        JPanel panel2 = new JPanel();
        panel2.setBackground(Color.blue);
        panel2.setPreferredSize(new Dimension(300, 400));
        panel2.setLayout(new GridLayout(11, 1, 5, 5));
        this.add(panel2);
        JPanel wrapper = new JPanel(); // white background by default
        wrapper.add(panel2);
        this.add(wrapper, BorderLayout.CENTER);
        JLabel joblabel = new JLabel();
        joblabel.setText("Job Title");
        joblabel.setForeground(Color.white);
        JTextField labelfield = new JTextField();
        panel2.add(joblabel);
        panel2.add(labelfield);
        JLabel companylabel = new JLabel();
        companylabel.setText("Company Name");
        companylabel.setForeground(Color.white);
        JTextField companyfield = new JTextField();
        panel2.add(companylabel);
        panel2.add(companyfield);
        JLabel locationlabel = new JLabel();
        locationlabel.setText("Location");
        locationlabel.setForeground(Color.white);
        JTextField locationfield = new JTextField();
        panel2.add(locationlabel);
        panel2.add(locationfield);
        JLabel salarylabel = new JLabel();
        salarylabel.setText("Salary");
        salarylabel.setForeground(Color.white);
        JTextField salaryfield = new JTextField();
        panel2.add(salarylabel);
        panel2.add(salaryfield);
        JLabel descriptionlabel = new JLabel();
        descriptionlabel.setText("Description");
        descriptionlabel.setForeground(Color.white);
        JTextField descriptionfield = new JTextField();
        panel2.add(descriptionlabel);
        panel2.add(descriptionfield);
        JButton postjob = new JButton("Post Job");
        panel2.add(postjob);
        postjob.addActionListener(e -> {
            String job = labelfield.getText();
            String company = companyfield.getText();
            String location = locationfield.getText();
            String description = descriptionfield.getText();
            String salary = salaryfield.getText();
            try {
                Connection conn = DbConnection.getConnection();
                String sql = "INSERT INTO jobs (title, company, location, salary, description) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, job);
                ps.setString(2, company);
                ps.setString(3, location);
                ps.setString(4, salary);
                ps.setString(5, description);

                ps.executeUpdate();
                conn.close();
                JOptionPane.showMessageDialog(this, "Job Posted Successfully!");

            } catch (Exception ex) {
                ex.printStackTrace();

            }
        });

    }

    public static void main(String[] args) {
        new EmployerDashboard().setVisible(true);

    }

}
