import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import com.toedter.calendar.JDateChooser;

public class Upadate extends JFrame {

    private JPanel contentPane;
    private JTextField txtName;
    private JTextField txtDes;
    private JTextField txtAddress;
    private JTextField txtEmail;
    private JTextField txtFname;
    private JTextField txtsal;
    private JTextField txtPh;
    private JTextField txtAdhaar;
    private JTextField txtQua;
    private JTextField txtEid;
    private JLabel lblName;
    private JLabel lblDob;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Upadate frame = new Upadate();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Upadate() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 882, 583);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(220, 220, 220));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // UI Components
        JLabel lblUpdate = new JLabel("Update Employee Detail");
        lblUpdate.setForeground(new Color(128, 0, 64));
        lblUpdate.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblUpdate.setBounds(280, 21, 247, 21);
        contentPane.add(lblUpdate);

        JLabel lblEid = new JLabel("Emp Id");
        lblEid.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblEid.setBounds(66, 94, 87, 21);
        contentPane.add(lblEid);

        txtName = new JTextField();
        txtName.setColumns(10);
        txtName.setBounds(209, 139, 143, 28);
        contentPane.add(txtName);

        txtDes = new JTextField();
        txtDes.setColumns(10);
        txtDes.setBounds(209, 291, 143, 28);
        contentPane.add(txtDes);

        txtAddress = new JTextField();
        txtAddress.setColumns(10);
        txtAddress.setBounds(209, 247, 143, 28);
        contentPane.add(txtAddress);

        txtEmail = new JTextField();
        txtEmail.setColumns(10);
        txtEmail.setBounds(209, 339, 143, 28);
        contentPane.add(txtEmail);

        txtFname = new JTextField();
        txtFname.setColumns(10);
        txtFname.setBounds(612, 87, 143, 28);
        contentPane.add(txtFname);

        txtsal = new JTextField();
        txtsal.setColumns(10);
        txtsal.setBounds(612, 138, 143, 29);
        contentPane.add(txtsal);

        txtPh = new JTextField();
        txtPh.setColumns(10);
        txtPh.setBounds(612, 196, 143, 28);
        contentPane.add(txtPh);

        txtAdhaar = new JTextField();
        txtAdhaar.setColumns(10);
        txtAdhaar.setBounds(612, 291, 143, 28);
        contentPane.add(txtAdhaar);

        txtQua = new JTextField();
        txtQua.setColumns(10);
        txtQua.setBounds(612, 251, 143, 28);
        contentPane.add(txtQua);

        // Back Button
        JButton btnBack = new JButton("Back");
        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Options o = new Options();
                o.setVisible(true);
                dispose();
            }
        });
        btnBack.setForeground(new Color(128, 128, 192));
        btnBack.setFont(new Font("Tahoma", Font.BOLD, 16));
        btnBack.setBackground(Color.BLACK);
        btnBack.setBounds(520, 449, 115, 28);
        contentPane.add(btnBack);

        // Update Button
        JButton btnUpdate = new JButton("Update");
        btnUpdate.setForeground(new Color(128, 128, 192));
        btnUpdate.setFont(new Font("Tahoma", Font.BOLD, 16));
        btnUpdate.setBackground(Color.BLACK);
        btnUpdate.setBounds(209, 449, 115, 28);
        contentPane.add(btnUpdate);
        
        txtEid = new JTextField();
        txtEid.setBounds(209, 94, 143, 22);
        contentPane.add(txtEid);
        txtEid.setColumns(10);
        
        lblName = new JLabel("Name");
        lblName.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblName.setBounds(66, 139, 87, 21);
        contentPane.add(lblName);
        
        lblDob = new JLabel("Date of Birth");
        lblDob.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblDob.setBounds(66, 196, 100, 21);
        contentPane.add(lblDob);
        
        JDateChooser dateChooser = new JDateChooser();
        dateChooser.setBounds(209, 194, 143, 30);
        contentPane.add(dateChooser);
        
        JLabel lblAddress = new JLabel("Address");
        lblAddress.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblAddress.setBounds(66, 254, 87, 21);
        contentPane.add(lblAddress);
        
        JLabel lblDes = new JLabel("Designation");
        lblDes.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblDes.setBounds(66, 305, 100, 21);
        contentPane.add(lblDes);
        
        JLabel lblEmail = new JLabel("Email");
        lblEmail.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblEmail.setBounds(66, 346, 87, 21);
        contentPane.add(lblEmail);
        
        JLabel lblFname = new JLabel("Father Name");
        lblFname.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblFname.setBounds(452, 87, 106, 21);
        contentPane.add(lblFname);
        
        JLabel lblSal = new JLabel("Salary");
        lblSal.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblSal.setBounds(452, 140, 87, 21);
        contentPane.add(lblSal);
        
        JLabel lblPh = new JLabel("Phone No");
        lblPh.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblPh.setBounds(452, 203, 87, 21);
        contentPane.add(lblPh);
        
        JLabel lblQua = new JLabel("Qualification");
        lblQua.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblQua.setBounds(450, 254, 131, 21);
        contentPane.add(lblQua);
        
        JLabel lblAdhaar = new JLabel("Adhaar No");
        lblAdhaar.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblAdhaar.setBounds(452, 298, 87, 21);
        contentPane.add(lblAdhaar);

        // Action listener for update button
        btnUpdate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String empId = txtEid.getText().trim();
                String name = txtName.getText().trim();
                String address = txtAddress.getText().trim();
                String designation = txtAddress.getText().trim();
                String fathersName = txtFname.getText().trim();
                String salary = txtsal.getText().trim();
                String phone = txtPh.getText().trim();
                String qualification = txtQua.getText().trim();
                String adhaar = txtAdhaar.getText().trim();
                String email = txtEmail.getText().trim();
                String dob = txtDes.getText().trim();

                // Ensure all required fields are not empty
                if (empId.isEmpty() || name.isEmpty() || address.isEmpty() || designation.isEmpty() || 
                    fathersName.isEmpty() || salary.isEmpty() || phone.isEmpty() || 
                    qualification.isEmpty() || adhaar.isEmpty() || email.isEmpty() || dob.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill all fields!");
                } else {
                    // Update logic in database
                    updateEmployeeDetails(empId, name, address, designation, fathersName, salary, phone, qualification, adhaar, email, dob);
                }
            }
        });
    }

    // Method to fetch employee details from the database based on selected EmpId
    private void fetchEmployeeDetails(String empId) {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydatabase", "root", "password")) {
            String query = "SELECT * FROM Employee WHERE EmpId = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, empId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                txtName.setText(rs.getString("Name"));
                txtAddress.setText(rs.getString("Address"));
                txtAddress.setText(rs.getString("Designation"));
                txtFname.setText(rs.getString("FathersName"));
                txtsal.setText(rs.getString("Salary"));
                txtPh.setText(rs.getString("PhoneNumber"));
                txtQua.setText(rs.getString("Qualification"));
                txtAdhaar.setText(rs.getString("AdhaarNumber"));
                txtEmail.setText(rs.getString("Email"));
                txtDes.setText(rs.getString("DOB"));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // Method to update employee details in the database
    private void updateEmployeeDetails(String empId, String name, String address, String designation, String fathersName,
                                       String salary, String phone, String qualification, String adhaar, String email, String dob) {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydatabase", "root", "password")) {
            // SQL query to update employee details
            String query = "UPDATE Employee SET Name = ?, Address = ?, Designation = ?, FathersName = ?, Salary = ?, " +
                           "PhoneNumber = ?, Qualification = ?, AdhaarNumber = ?, Email = ?, DOB = ? WHERE EmpId = ?";
            
            PreparedStatement stmt = conn.prepareStatement(query);
            
            // Set the parameters for the SQL query
            stmt.setString(1, name);
            stmt.setString(2, address);
            stmt.setString(3, designation);
            stmt.setString(4, fathersName);
            stmt.setString(5, salary);
            stmt.setString(6, phone);
            stmt.setString(7, qualification);
            stmt.setString(8, adhaar);
            stmt.setString(9, email);
            stmt.setString(10, dob);
            stmt.setString(11, empId); // EmpId to specify which record to update
            
            // Execute the update
            int rowsUpdated = stmt.executeUpdate();
            
            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "Employee details updated successfully!");
            } else {
                JOptionPane.showMessageDialog(null, "No employee found with the provided ID.");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error while updating employee details: " + ex.getMessage());
        }
    }
}
