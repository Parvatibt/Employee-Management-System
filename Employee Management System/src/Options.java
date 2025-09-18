import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;



public class Options extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Options frame = new Options();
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
	public Options() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 766, 509);
		contentPane = new JPanel();
		contentPane.setForeground(new Color(0, 0, 0));
		contentPane.setBackground(new Color(220, 220, 220));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnAdd = new JButton("Add Employee");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Add a=new Add();
				a.setVisible(true);
				dispose();
				
			}
		});
		btnAdd.setBackground(new Color(0, 0, 0));
		btnAdd.setForeground(new Color(255, 255, 255));
		btnAdd.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnAdd.setBounds(89, 121, 177, 34);
		contentPane.add(btnAdd);
		
		JButton btnView = new JButton("View Employees");
		btnView.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				View v=new View();
				v.setVisible(true);
				dispose();
			}
		});
		btnView.setForeground(Color.WHITE);
		btnView.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnView.setBackground(new Color(0, 0, 0));
		btnView.setBounds(423, 121, 177, 34);
		contentPane.add(btnView);
		
		JButton btnRemove = new JButton("Remove Employee");
		btnRemove.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Remove r=new Remove();
				r.setVisible(true);
				dispose();
			}
		});
		btnRemove.setForeground(Color.WHITE);
		btnRemove.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnRemove.setBackground(new Color(0, 0, 0));
		btnRemove.setBounds(89, 280, 177, 34);
		contentPane.add(btnRemove);
		
		JButton btnUpdate = new JButton("Update Employee");
		btnUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Upadate u=new Upadate();
				u.setVisible(true);
				dispose();
				
							}
			
		});
		btnUpdate.setForeground(Color.WHITE);
		btnUpdate.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnUpdate.setBackground(new Color(0, 0, 0));
		btnUpdate.setBounds(423, 280, 177, 34);
		contentPane.add(btnUpdate);
		
		
	}
}
