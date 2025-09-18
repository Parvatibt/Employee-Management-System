import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.*;
import java.awt.Color;

public class Login extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtusr;
    private JTextField txtpswd;

    // Database connection details
    private static final String DB_URL = "jdbc:mysql://localhost:3306/mydatabase"; // Your DB URL
    private static final String DB_USERNAME = "root"; // Your DB username
    private static final String DB_PASSWORD = "Parvati@2549"; // Your DB password

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Login frame = new Login();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Login() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 813, 537);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(220, 220, 220));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblNewLabel = new JLabel("Username");
        lblNewLabel.setBounds(87, 96, 97, 29);
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 19));
        contentPane.add(lblNewLabel);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(87, 200, 97, 29);
        lblPassword.setFont(new Font("Tahoma", Font.PLAIN, 19));
        contentPane.add(lblPassword);

        txtusr = new JTextField();
        txtusr.setBounds(255, 96, 178, 28);
        contentPane.add(txtusr);
        txtusr.setColumns(10);

        txtpswd = new JTextField();
        txtpswd.setBounds(255, 205, 178, 28);
        txtpswd.setColumns(10);
        contentPane.add(txtpswd);

        JButton btnNewButton = new JButton("Login");
        btnNewButton.setBackground(new Color(255, 0, 128));
        btnNewButton.setBounds(255, 327, 157, 35);
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = txtusr.getText();
                String password = txtpswd.getText();

                // Database query with PreparedStatement
                String query = "SELECT * FROM Login WHERE username =? AND password = ?";

                try (Connection connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
                     PreparedStatement preparedStatement = connection.prepareStatement(query)) {

                    // Set the username and password in the query
                    preparedStatement.setString(1, username);
                    preparedStatement.setString(2, password);

                    ResultSet rs = preparedStatement.executeQuery();

                    if (rs.next()) {
                        setVisible(false); // Hide the login screen if successful
                        //JOptionPane.showMessageDialog(contentPane, "Login Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        Options o=new Options();
                        o.setVisible(true);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(contentPane, "Invalid Username or Password", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    

                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(contentPane, "Connection Failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 22));
        contentPane.add(btnNewButton);

        JLabel lblNewLabel_1 = new JLabel("");
        lblNewLabel_1.setBounds(530, 72, 157, 244);
        lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\parva\\Desktop\\login4.jpg"));
        contentPane.add(lblNewLabel_1);
    }
}
