package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.AbstractAction;
import java.awt.event.ActionEvent;
import javax.swing.Action;
import javax.swing.BorderFactory;

import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;

import javax.swing.JTextField;

public class login {

	private JFrame frame;
	private final Action action = new SwingAction();
	private JTextField username;
	private JTextField password;
	static String inputted_username, inputted_password;
	boolean invalidpass;
	
	static ArrayList<String> cUsername = new ArrayList<String>(Arrays.asList("luis", "maye", "jull"));
	static ArrayList<String> cPassword = new ArrayList<String>(Arrays.asList("1111", "2222", "3333"));
	boolean cashier_login;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					login window = new login();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public login() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setPreferredSize(new Dimension(922, 680));
        frame.pack();
        frame.setSize(922, 680);
        frame.setVisible(true);
        frame.getContentPane().setLayout(null);
        
        username = new JTextField();
        username.setBackground(new Color(249, 221, 186));
        username.setFont(new Font("Arial", Font.PLAIN, 40));
        username.setColumns(10);
        username.setBounds(301, 293, 534, 48);
        username.setBorder(BorderFactory.createEmptyBorder());
        username.setOpaque(false);
        frame.getContentPane().add(username);
        
        password = new JTextField();
        password.setBackground(new Color(249, 221, 186));
        password.setFont(new Font("Arial", Font.PLAIN, 40));
        password.setColumns(10);
        password.setBounds(301, 411, 528, 48);
        password.setBorder(BorderFactory.createEmptyBorder());
        password.setOpaque(false);
        frame.getContentPane().add(password);
        
        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 0, 0);
        frame.getContentPane().add(panel);
        panel.setLayout(new GridLayout(1, 0, 0, 0));
        
        JButton login = new JButton("");
        login.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		inputted_username = username.getText();
        		inputted_password = password.getText();
        		if (inputted_username.isBlank()) {
        			JOptionPane.showMessageDialog(null, "empty Username");
        		} else if (inputted_password.isBlank()) {
        			JOptionPane.showMessageDialog(null, "empty Password");
        		} else {  
        			
        			for (char c : inputted_password.toCharArray()) {
				        if (!Character.isDigit(c)) {
				        	invalidpass = true;
				        } else if (inputted_password.length() != 4) {
				        	invalidpass = true;
				        } else {
				        	invalidpass = false;
				        }
					}
        			
					if (cUsername.contains(inputted_username) && cPassword.contains(inputted_password)) {
						cashier_login = true;
					}
        			
        			if(invalidpass) {
        				JOptionPane.showMessageDialog(null, "enter 4 digit numbers");
        			} else if (inputted_username.equals("admin") && inputted_password.equals("1234")) {
        				frame.setVisible(false);
        				//admin frame
                		adminCategory ac= new adminCategory();
                		ac.isVisible();
                		System.out.println("admin");
        			} else if (cashier_login) {
        				//cashier frame
        				frame.setVisible(false);
                		newOrder no= new newOrder();
                		no.isVisible();
                		System.out.println("cashier");
        			} else {
        				JOptionPane.showMessageDialog(null, "wrong combination");
        			}
        		}
        	}
        });
        login.setBounds(354, 567, 198, 55);
        login.setOpaque(false);
        login.setContentAreaFilled(false);
        login.setBorderPainted(false);
        frame.getContentPane().add(login);
        
        JLabel lblNewLabel = new JLabel("New label");
        lblNewLabel.setBounds(0, 0, 905, 640);
        lblNewLabel.setIcon(new ImageIcon("C:\\Users\\acer\\eclipse-workspace\\EclipseFIle\\images\\login (Custom).png"));
        frame.getContentPane().add(lblNewLabel);
        frame.setVisible(true);
	}
	
	private class SwingAction extends AbstractAction {
		public SwingAction() {
			putValue(NAME, "SwingAction");
			putValue(SHORT_DESCRIPTION, "Some short description");
		}
		public void actionPerformed(ActionEvent e) {
		}
	}
	
	public boolean isVisible() {
	    // code to check if the object is visible
	    return true;
	}
}
