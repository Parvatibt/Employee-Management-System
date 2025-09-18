import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;

public class Conn extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    // Database connection details
    private static final String DB_URL = "jdbc:mysql://localhost:3306/mydatabase"; // Replace with your DB name
    private static final String USERNAME = "root"; // Replace with your DB username
    private static final String PASSWORD = "Parvati@2549"; // Replace with your DB password

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Conn frame = new Conn();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public Conn() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 645, 435);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Label
        JLabel lblMessage = new JLabel("Database Connection Status:");
        lblMessage.setBounds(46, 103, 200, 20);
        contentPane.add(lblMessage);

        // Button to connect to the database
        JButton btnConnect = new JButton("Connect to Database");
        btnConnect.setBounds(46, 133, 200, 30);
        contentPane.add(btnConnect);

        // Action listener for the button
        btnConnect.addActionListener(e -> {
            try {
                // Attempt to establish the connection
                Connection connection = DriverManager.getConnection(DB_URL, USERNAME, PASSWORD);

                // Optionally execute a query to check the connection
                Statement statement = connection.createStatement();
                // You can execute a simple query like "SELECT 1" to check connection
                statement.executeQuery("SELECT 1");

                // Show success message
                JOptionPane.showMessageDialog(contentPane, "Connection Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);

                // Close the connection
                connection.close();
            } catch (SQLException ex) {
                // Show error message if connection fails
                JOptionPane.showMessageDialog(contentPane, "Connection Failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
