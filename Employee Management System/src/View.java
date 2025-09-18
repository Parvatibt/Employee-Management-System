import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.sql.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.Color;

public class View extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextArea textArea;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                View frame = new View();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

   
    
    public View() {
       
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 964, 540);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(220, 220, 220));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblSearch = new JLabel("Search by Employee Id");
        lblSearch.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblSearch.setBounds(31, 21, 161, 13);
        contentPane.add(lblSearch);

        JComboBox<String> comboBox = new JComboBox<>();
        comboBox.setBounds(233, 18, 125, 21);
        contentPane.add(comboBox);
        comboBox.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    // Call the searchEmployee method when Enter is pressed
                    searchEmployee(comboBox);
                }
            }
        });

        JButton btnBack = new JButton("Back");
        btnBack.addActionListener(e -> {
            Options o = new Options();
            o.setVisible(true);
            dispose();
        });
        btnBack.setFont(new Font("Tahoma", Font.BOLD, 18));
        btnBack.setBounds(402, 70, 150, 30);
        contentPane.add(btnBack);

        JButton btnFetch = new JButton("Fetch IDs");
        btnFetch.addActionListener(e -> fetchEmployeeIds(comboBox));
        btnFetch.setFont(new Font("Tahoma", Font.BOLD, 18));
        btnFetch.setBounds(20, 70, 150, 30);
        contentPane.add(btnFetch);

        JButton btnPrint = new JButton("Show");
        btnPrint.addActionListener(e -> searchEmployee(comboBox));
        btnPrint.setFont(new Font("Tahoma", Font.BOLD, 18));
        btnPrint.setBounds(208, 70, 150, 30);
        contentPane.add(btnPrint);

        JButton btnShowAll = new JButton("Show All");
        btnShowAll.addActionListener(e -> showAllEmployees());
        btnShowAll.setFont(new Font("Tahoma", Font.BOLD, 18));
        btnShowAll.setBounds(610, 70, 150, 30);
        contentPane.add(btnShowAll);

        textArea = new JTextArea();
        textArea.setBackground(new Color(255, 255, 255));
        textArea.setEditable(false);
        textArea.setBounds(20, 121, 920, 361);
        contentPane.add(textArea);
    }

    /**
     * Fetch Employee IDs from the database and populate the combo box.
     */
    private void fetchEmployeeIds(JComboBox<String> comboBox) {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;

        try {
            // Database connection parameters
            String url = "jdbc:mysql://localhost:3306/mydatabase";
            String username = "root";
            String password = "Parvati@2549";

            // Establish the connection
            connection = DriverManager.getConnection(url, username, password);

            // Query to fetch EmpId from Employee table
            String query = "SELECT EmpId FROM Employee";
            statement = connection.prepareStatement(query);

            // Execute the query
            resultSet = statement.executeQuery();

            // Clear existing items in the comboBox
            comboBox.removeAllItems();

            // Add a default prompt in the comboBox
            comboBox.addItem("Select Employee ID");

            // Populate the comboBox with EmpId values
            while (resultSet.next()) {
                comboBox.addItem(resultSet.getString("EmpId"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
        } finally {
            // Close resources
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }


    /**
     * Display all employees in the JTextArea.
     */
    
    private void showAllEmployees() {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;

        try {
            // Database connection parameters
            String url = "jdbc:mysql://localhost:3306/mydatabase";
            String username = "root";
            String password = "Parvati@2549";

            // Establish the connection
            connection = DriverManager.getConnection(url, username, password);

            // Query to fetch all records from Employee table
            String query = "SELECT * FROM Employee";
            statement = connection.prepareStatement(query);

            // Execute the query
            resultSet = statement.executeQuery();

            // StringBuilder to format the table data
            StringBuilder allEmployees = new StringBuilder();

            // Append column headers
            allEmployees.append("EmpId\tName\tDOB\tAddress\tDesignation\tFathersName\tSalary\tPhoneNumber\tQualification\tAdhaarNumber\tEmail\n");
            allEmployees.append("---------------------------------------------------------------------------------------------------------------\n");

            // Append each row
            while (resultSet.next()) {
                allEmployees.append(resultSet.getInt("EmpId")).append("\t")
                            .append(resultSet.getString("Name")).append("\t")
                            .append(resultSet.getDate("DOB")).append("\t")
                            .append(resultSet.getString("Address")).append("\t")
                            .append(resultSet.getString("Designation")).append("\t")
                            .append(resultSet.getString("FathersName")).append("\t")
                            .append(resultSet.getDouble("Salary")).append("\t")
                            .append(resultSet.getString("PhoneNumber")).append("\t")
                            .append(resultSet.getString("Qualification")).append("\t")
                            .append(resultSet.getString("AdhaarNumber")).append("\t")
                            .append(resultSet.getString("Email")).append("\n");
            }

            // Set the formatted data to the JTextArea
            if (textArea != null) {
                textArea.setText(allEmployees.toString());
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close resources
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }


    /**
     * Search for a specific employee based on EmpId and display their details.
     */
    private void searchEmployee(JComboBox<String> comboBox) {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;

        try {
            // Database connection parameters
            String url = "jdbc:mysql://localhost:3306/mydatabase";
            String username = "root";
            String password = "Parvati@2549";

            // Establish the connection
            connection = DriverManager.getConnection(url, username, password);

            // Get selected Employee ID from the comboBox
            String selectedEmpId = (String) comboBox.getSelectedItem();

            if (selectedEmpId == null || selectedEmpId.equals("Select Employee ID")) {
                textArea.setText("Please select a valid Employee ID!");
                return;
            }

            // Query to fetch all details for the selected EmpId
            String query = "SELECT * FROM Employee WHERE EmpId = ?";
            statement = connection.prepareStatement(query);
            statement.setString(1, selectedEmpId);

            resultSet = statement.executeQuery();

            // If an employee is found, display the details
            if (resultSet.next()) {
                StringBuilder employeeDetails = new StringBuilder();
                employeeDetails.append("Employee ID: ").append(resultSet.getString("EmpId")).append("\n");
                employeeDetails.append("Name: ").append(resultSet.getString("Name")).append("\n");
                employeeDetails.append("Date of Birth: ").append(resultSet.getString("DOB")).append("\n");
                employeeDetails.append("Address: ").append(resultSet.getString("Address")).append("\n");
                employeeDetails.append("Designation: ").append(resultSet.getString("Designation")).append("\n");
                employeeDetails.append("Father's Name: ").append(resultSet.getString("FathersName")).append("\n");
                employeeDetails.append("Salary: ").append(resultSet.getString("Salary")).append("\n");
                employeeDetails.append("Phone Number: ").append(resultSet.getString("PhoneNumber")).append("\n");
                employeeDetails.append("Qualification: ").append(resultSet.getString("Qualification")).append("\n");
                employeeDetails.append("Aadhar Number: ").append(resultSet.getString("AdhaarNumber")).append("\n");
                employeeDetails.append("Email: ").append(resultSet.getString("Email")).append("\n");

                // Display the details in textArea
                textArea.setText(employeeDetails.toString());
            } else {
                textArea.setText("No details found for the selected Employee ID.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            textArea.setText("Error occurred while fetching employee details.");
        } finally {
            // Close resources
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}