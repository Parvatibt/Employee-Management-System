import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Remove extends JFrame {
    
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JComboBox<String> comboBox;  // For employee ID selection
    private JTextArea textAreaName, textAreaPhone, textAreaEmail;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Remove frame = new Remove();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Remove() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 843, 430);
        contentPane = new JPanel();
        contentPane.setForeground(new Color(0, 0, 0));
        contentPane.setBackground(new Color(255, 128, 192));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblEid = new JLabel("Emp Id");
        lblEid.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblEid.setBounds(29, 67, 89, 21);
        contentPane.add(lblEid);

        JLabel lblName = new JLabel("Name");
        lblName.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblName.setBounds(29, 115, 89, 21);
        contentPane.add(lblName);

        JLabel lblPh = new JLabel("Phone No");
        lblPh.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblPh.setBounds(29, 164, 89, 21);
        contentPane.add(lblPh);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblEmail.setBounds(29, 211, 89, 21);
        contentPane.add(lblEmail);

        JButton btnRem = new JButton("Remove");
        btnRem.setFont(new Font("Tahoma", Font.BOLD, 16));
        btnRem.setBounds(49, 307, 115, 30);
        contentPane.add(btnRem);

        JButton btnBack = new JButton("Back");
        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Options o = new Options();
                o.setVisible(true);
                dispose();
            }
        });
        btnBack.setFont(new Font("Tahoma", Font.BOLD, 16));
        btnBack.setBounds(221, 307, 123, 30);
        contentPane.add(btnBack);

        comboBox = new JComboBox<>();
        comboBox.setBounds(196, 58, 150, 30);
        contentPane.add(comboBox);

        // Employee info text areas
        textAreaName = new JTextArea();
        textAreaName.setBounds(196, 115, 150, 30);
        contentPane.add(textAreaName);

        textAreaPhone = new JTextArea();
        textAreaPhone.setBounds(196, 164, 150, 30);
        contentPane.add(textAreaPhone);

        textAreaEmail = new JTextArea();
        textAreaEmail.setBounds(196, 211, 150, 30);
        contentPane.add(textAreaEmail);

        JLabel lblImage = new JLabel("");
        lblImage.setIcon(new ImageIcon("C:\\Users\\parva\\Desktop\\Remove.jpg"));
        lblImage.setBounds(440, 10, 379, 373);
        contentPane.add(lblImage);

        // Populate the comboBox with employee IDs
        populateEmployeeIds();

        // Add an event listener to the comboBox for when an employee ID is selected
        comboBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedEmpId = (String) comboBox.getSelectedItem();
                if (selectedEmpId != null) {
                    loadEmployeeDetails(selectedEmpId);  // Load details when selection changes
                }
            }
        });

        // Remove button action
        btnRem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedEmpId = (String) comboBox.getSelectedItem();
                if (selectedEmpId == null) {
                    JOptionPane.showMessageDialog(null, "Please select a valid employee ID.");
                    return;
                }

                // Ask for confirmation before removing
                int confirmation = JOptionPane.showConfirmDialog(null, "Are you sure you want to remove this employee?", "Confirm Removal", JOptionPane.YES_NO_OPTION);
                if (confirmation == JOptionPane.YES_OPTION) {
                    // Remove employee from database
                    removeEmployeeFromDB(selectedEmpId);
                }
            }
        });
    }

    // Method to populate employee IDs into the comboBox
    private void populateEmployeeIds() {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydatabase", "root", "Parvati@2549")) {
            String query = "SELECT EmpId FROM Employee";
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                comboBox.addItem(rs.getString("EmpId"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error retrieving employee IDs: " + e.getMessage());
        }
    }

    // Method to load employee details into the text areas when an EmpId is selected
    private void loadEmployeeDetails(String empId) {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydatabase", "root", "Parvati@2549")) {
            String query = "SELECT Name, PhoneNumber, Email FROM Employee WHERE EmpId = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, empId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String name = rs.getString("Name");
                String phone = rs.getString("PhoneNumber");
                String email = rs.getString("Email");

                textAreaName.setText(name);
                textAreaPhone.setText(phone);
                textAreaEmail.setText(email);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error loading employee details: " + e.getMessage());
        }
    }

    // Method to remove employee from the database
    private void removeEmployeeFromDB(String empId) {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydatabase", "root", "Parvati@2549")) {
            String sql = "DELETE FROM Employee WHERE EmpId = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, empId);
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null, "Employee removed successfully.");
                comboBox.removeItem(empId);  // Remove ID from the comboBox
                textAreaName.setText("");
                textAreaPhone.setText("");
                textAreaEmail.setText("");
            } else {
                JOptionPane.showMessageDialog(null, "Failed to remove employee.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error removing employee: " + e.getMessage());
        }
    }
}
