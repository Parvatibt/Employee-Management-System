import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import com.toedter.calendar.JDateChooser;

public class Add extends JFrame {

    private JPanel contentPane;
    private JTextField txtName, txtAddress, txtEmail, txtAdhaar, txtSal, txtEid, txtDes, txtFname, txtPh;
    private JDateChooser dateChooser;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Add frame = new Add();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Add() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 882, 583);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(220, 220, 220));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitle = new JLabel("Add Employee");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblTitle.setBounds(350, 20, 200, 30);
        contentPane.add(lblTitle);

        // Labels and Text Fields
        JLabel lblEid = new JLabel("Emp Id");
        lblEid.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblEid.setBounds(66, 94, 87, 21);
        contentPane.add(lblEid);
        txtEid = new JTextField();
        txtEid.setBounds(209, 94, 143, 28);
        contentPane.add(txtEid);

        JLabel lblName = new JLabel("Name");
        lblName.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblName.setBounds(66, 146, 87, 21);
        contentPane.add(lblName);
        txtName = new JTextField();
        txtName.setBounds(209, 139, 143, 28);
        contentPane.add(txtName);

        JLabel lblAddress = new JLabel("Address");
        lblAddress.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblAddress.setBounds(66, 248, 87, 21);
        contentPane.add(lblAddress);
        txtAddress = new JTextField();
        txtAddress.setBounds(209, 247, 143, 28);
        contentPane.add(txtAddress);

        JLabel lblDes = new JLabel("Designation");
        lblDes.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblDes.setBounds(65, 294, 100, 21);
        contentPane.add(lblDes);
        txtDes = new JTextField();
        txtDes.setBounds(209, 287, 143, 28);
        contentPane.add(txtDes);

        JLabel lblDob = new JLabel("Date of Birth");
        lblDob.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblDob.setBounds(66, 197, 100, 21);
        contentPane.add(lblDob);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblEmail.setBounds(66, 346, 87, 21);
        contentPane.add(lblEmail);
        txtEmail = new JTextField();
        txtEmail.setBounds(209, 339, 143, 28);
        contentPane.add(txtEmail);

        JLabel lblAdhaar = new JLabel("Adhaar No");
        lblAdhaar.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblAdhaar.setBounds(463, 294, 87, 21);
        contentPane.add(lblAdhaar);
        txtAdhaar = new JTextField();
        txtAdhaar.setBounds(606, 293, 143, 28);
        contentPane.add(txtAdhaar);

        JLabel lblSal = new JLabel("Salary");
        lblSal.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblSal.setBounds(463, 140, 87, 21);
        contentPane.add(lblSal);
        txtSal = new JTextField();
        txtSal.setBounds(606, 144, 143, 30);
        contentPane.add(txtSal);

        JLabel lblPh = new JLabel("Phone No");
        lblPh.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblPh.setBounds(463, 197, 87, 21);
        contentPane.add(lblPh);
        txtPh = new JTextField();
        txtPh.setBounds(606, 196, 143, 28);
        contentPane.add(txtPh);

        JLabel lblFname = new JLabel("Father Name");
        lblFname.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblFname.setBounds(463, 94, 106, 21);
        contentPane.add(lblFname);
        txtFname = new JTextField();
        txtFname.setBounds(606, 93, 143, 28);
        contentPane.add(txtFname);

        JComboBox<String> comboBox = new JComboBox<>();
        comboBox.setModel(new DefaultComboBoxModel<>(new String[]{"", "BCA", "BBA", "BSc", "BCom", "BA", "BTech", "MCA", "MBA", "MSc", "MA", "MCom", "MTech"}));
        comboBox.setBounds(606, 248, 143, 24);
        contentPane.add(comboBox);

        // Add Button
        JButton btnAdd = new JButton("Add");
        btnAdd.addActionListener(e -> {
            try {
                // Check if any field is empty
                if (txtEid.getText().isEmpty() || txtName.getText().isEmpty() || txtAddress.getText().isEmpty() ||
                    txtDes.getText().isEmpty() || txtEmail.getText().isEmpty() || txtSal.getText().isEmpty() ||
                    txtPh.getText().isEmpty() || txtFname.getText().isEmpty() || txtAdhaar.getText().isEmpty() ||
                    comboBox.getSelectedItem().toString().isEmpty() || dateChooser.getDate() == null) {
                    
                    JOptionPane.showMessageDialog(null, "Please fill all the fields!");
                    return;
                }

                // Database Connection
                String url = "jdbc:mysql://localhost:3306/mydatabase";
                String user = "root";
                String password = "Parvati@2549";

                Connection con = DriverManager.getConnection(url, user, password);
                String query = "INSERT INTO employee (EmpId, Name, DOB, Address, Designation, FathersName, Salary, PhoneNumber, Qualification, AdhaarNumber, Email) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(query);

                // Set parameters
                pst.setInt(1, Integer.parseInt(txtEid.getText())); // EmpId
                pst.setString(2, txtName.getText());              // Name
                pst.setDate(3, new java.sql.Date(dateChooser.getDate().getTime())); // DOB
                pst.setString(4, txtAddress.getText());           // Address
                pst.setString(5, txtDes.getText());               // Designation
                pst.setString(6, txtFname.getText());             // FathersName
                pst.setDouble(7, Double.parseDouble(txtSal.getText())); // Salary
                pst.setString(8, txtPh.getText());                // PhoneNumber
                pst.setString(9, comboBox.getSelectedItem().toString()); // Qualification
                pst.setString(10, txtAdhaar.getText());           // AdhaarNumber
                pst.setString(11, txtEmail.getText());            // Email

                pst.executeUpdate();
                JOptionPane.showMessageDialog(null, "Employee Added Successfully!");
                con.close();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        });

        btnAdd.setFont(new Font("Tahoma", Font.BOLD, 18));
        btnAdd.setBounds(209, 440, 150, 30);
        contentPane.add(btnAdd);

        // Back Button
        JButton btnBack = new JButton("Back");
        btnBack.addActionListener(e -> {
            Options o = new Options();
            o.setVisible(true);
            dispose();
        });
        btnBack.setFont(new Font("Tahoma", Font.BOLD, 18));
        btnBack.setBounds(472, 440, 150, 30);
        contentPane.add(btnBack);
        
        JLabel lblQua = new JLabel("Qualification");
        lblQua.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblQua.setBounds(463, 248, 131, 21);
        contentPane.add(lblQua);
        
        dateChooser = new JDateChooser();
        dateChooser.setBounds(209, 197, 143, 30);
        contentPane.add(dateChooser);
    }
}
