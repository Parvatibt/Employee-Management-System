import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.text.SimpleDateFormat;

public class Update extends JFrame {

    private JPanel contentPane;
    private JTextField txtName;
    private JTextField txtDes;
    private JTextField txtAddress;
    private JTextField txtEmail;
    private JTextField txtFname;
    private JTextField txtSal;
    private JTextField txtPh;
    private JTextField txtAdhaar;
    private JTextField txtQua;
    private JTextField txtEid;
    private JDateChooser dateChooser;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Update frame = new Update();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Update() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 900, 600);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblUpdate = new JLabel("Update Employee Detail");
        lblUpdate.setForeground(new Color(128, 0, 64));
        lblUpdate.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblUpdate.setBounds(330, 20, 250, 30);
        contentPane.add(lblUpdate);

        JLabel lblEid = new JLabel("Emp Id");
        lblEid.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblEid.setBounds(50, 80, 120, 30);
        contentPane.add(lblEid);

        txtEid = new JTextField();
        txtEid.setBounds(180, 80, 150, 30);
        contentPane.add(txtEid);

        JLabel lblName = new JLabel("Name");
        lblName.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblName.setBounds(50, 130, 120, 30);
        contentPane.add(lblName);

        txtName = new JTextField();
        txtName.setBounds(180, 130, 150, 30);
        contentPane.add(txtName);

        JLabel lblDob = new JLabel("Date of Birth");
        lblDob.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblDob.setBounds(50, 180, 120, 30);
        contentPane.add(lblDob);

        dateChooser = new JDateChooser();
        dateChooser.setBounds(180, 180, 150, 30);
        contentPane.add(dateChooser);

        JLabel lblAddress = new JLabel("Address");
        lblAddress.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblAddress.setBounds(50, 230, 120, 30);
        contentPane.add(lblAddress);

        txtAddress = new JTextField();
        txtAddress.setBounds(180, 230, 150, 30);
        contentPane.add(txtAddress);

        JLabel lblDes = new JLabel("Designation");
        lblDes.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblDes.setBounds(50, 280, 120, 30);
        contentPane.add(lblDes);

        txtDes = new JTextField();
        txtDes.setBounds(180, 280, 150, 30);
        contentPane.add(txtDes);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblEmail.setBounds(50, 330, 120, 30);
        contentPane.add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(180, 330, 150, 30);
        contentPane.add(txtEmail);

        JLabel lblFname = new JLabel("Father's Name");
        lblFname.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblFname.setBounds(400, 80, 120, 30);
        contentPane.add(lblFname);

        txtFname = new JTextField();
        txtFname.setBounds(530, 80, 150, 30);
        contentPane.add(txtFname);

        JLabel lblSal = new JLabel("Salary");
        lblSal.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblSal.setBounds(400, 130, 120, 30);
        contentPane.add(lblSal);

        txtSal = new JTextField();
        txtSal.setBounds(530, 130, 150, 30);
        contentPane.add(txtSal);

        JLabel lblPh = new JLabel("Phone No");
        lblPh.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblPh.setBounds(400, 180, 120, 30);
        contentPane.add(lblPh);

        txtPh = new JTextField();
        txtPh.setBounds(530, 180, 150, 30);
        contentPane.add(txtPh);

        JLabel lblQua = new JLabel("Qualification");
        lblQua.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblQua.setBounds(400, 230, 120, 30);
        contentPane.add(lblQua);

        txtQua = new JTextField();
        txtQua.setBounds(530, 230, 150, 30);
        contentPane.add(txtQua);

        JLabel lblAdhaar = new JLabel("Adhaar No");
        lblAdhaar.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblAdhaar.setBounds(400, 280, 120, 30);
        contentPane.add(lblAdhaar);

        txtAdhaar = new JTextField();
        txtAdhaar.setBounds(530, 280, 150, 30);
        contentPane.add(txtAdhaar);

        JButton btnBack = new JButton("Back");
        btnBack.addActionListener(e -> {
            Options o = new Options();
            o.setVisible(true);
            dispose();
        });
        btnBack.setForeground(new Color(128, 128, 192));
        btnBack.setFont(new Font("Tahoma", Font.BOLD, 16));
        btnBack.setBackground(Color.BLACK);
        btnBack.setBounds(520, 450, 115, 30);
        contentPane.add(btnBack);

        JButton btnUpdate = new JButton("Update");
        btnUpdate.setForeground(new Color(128, 128, 192));
        btnUpdate.setFont(new Font("Tahoma", Font.BOLD, 16));
        btnUpdate.setBackground(Color.BLACK);
        btnUpdate.setBounds(180, 450, 115, 30);
        contentPane.add(btnUpdate);

        btnUpdate.addActionListener(e -> {
            String empId = txtEid.getText().trim();
            String name = txtName.getText().trim();
            String address = txtAddress.getText().trim();
            String designation = txtDes.getText().trim();
            String fathersName = txtFname.getText().trim();
            String salary = txtSal.getText().trim();
            String phone = txtPh.getText().trim();
            String qualification = txtQua.getText().trim();
            String adhaar = txtAdhaar.getText().trim();
            String email = txtEmail.getText().trim();

            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            String dob = dateChooser.getDate() != null ? dateFormat.format(dateChooser.getDate()) : "";

            if (empId.isEmpty() || name.isEmpty() || address.isEmpty() || designation.isEmpty() ||
                fathersName.isEmpty() || salary.isEmpty() || phone.isEmpty() ||
                qualification.isEmpty() || adhaar.isEmpty() || email.isEmpty() || dob.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all fields!");
            } else {
                updateEmployeeDetails(empId, name, address, designation, fathersName, salary, phone, qualification, adhaar, email, dob);
            }
        });
    }

    private void updateEmployeeDetails(String empId, String name, String address, String designation, String fathersName,
            String salary, String phone, String qualification, String adhaar, String email, String dob) {
try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydatabase", "root", "Parvati@2549")) {
String query = "UPDATE Employee SET Name = ?, Address = ?, Designation = ?, FathersName = ?, Salary = ?, " +
"PhoneNumber = ?, Qualification = ?, AdhaarNumber = ?, Email = ?, DOB = ? WHERE EmpId = ?";
PreparedStatement stmt = conn.prepareStatement(query);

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
stmt.setString(11, empId);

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