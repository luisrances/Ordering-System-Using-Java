package main;

import java.awt.Dimension;
import java.awt.EventQueue;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class customerInfo extends JFrame {
	
	private JFrame frame;
	private JTextField nameField, contactField, addressField;
	private JButton nextButton, cancelButton;
	static String inputted_name, inputted_contactNumber, inputted_address;
	boolean invalidcn;
	static int numberOfOrders = 0;
	/**
	 * Launch the application.
	 */
	public static void main() {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					customerInfo frame = new customerInfo();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public customerInfo() {
		frame = new JFrame();
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setPreferredSize(new Dimension(922, 680));
        frame.pack();
        frame.getContentPane().setLayout(null);
        
        JPanel panel = new JPanel();
        frame.getContentPane().add(panel);
        frame.setSize(922, 680);
        frame.setVisible(true);
        
        nameField = new JTextField();
        nameField.setText(inputted_name);
        nameField.setBackground(new Color(249, 221, 186));
        nameField.setFont(new Font("Arial", Font.PLAIN, 40));
        nameField.setColumns(10);
        nameField.setBounds(232, 177, 601, 44);
        nameField.setBorder(BorderFactory.createEmptyBorder());
        nameField.setOpaque(false);
        frame.getContentPane().add(nameField);
        
        contactField = new JTextField();
		contactField.setText(inputted_contactNumber);
        contactField.setBackground(new Color(249, 221, 186));
        contactField.setFont(new Font("Arial", Font.PLAIN, 40));
        contactField.setColumns(10);
        contactField.setBounds(232, 300, 601, 44);
        contactField.setBorder(BorderFactory.createEmptyBorder());
        contactField.setOpaque(false);
        frame.getContentPane().add(contactField);
        
        addressField = new JTextField();
		addressField.setText(inputted_address);
        addressField.setBackground(new Color(249, 221, 186));
        addressField.setFont(new Font("Arial", Font.PLAIN, 40));
        addressField.setColumns(10);
        addressField.setBounds(232, 425, 601, 44);
        addressField.setBorder(BorderFactory.createEmptyBorder());
        addressField.setOpaque(false);
        frame.getContentPane().add(addressField);
        
        nextButton = new JButton("");
        nextButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		inputted_name = nameField.getText();
        		inputted_contactNumber = contactField.getText();
        		inputted_address = addressField.getText();
        		
        		if (inputted_name.isBlank()) {
        			JOptionPane.showMessageDialog(null, "empty Name");
        		} else if (inputted_contactNumber.isBlank()) {
        			JOptionPane.showMessageDialog(null, "empty Contact Number");
        		} else if (inputted_address.isBlank()) {
        			JOptionPane.showMessageDialog(null, "empty Address");
        		} else {
        			for (char c : inputted_contactNumber.toCharArray()) {
				        if (!Character.isDigit(c)) {
				        	invalidcn = true;
				        } else if (inputted_contactNumber.length() != 11) {
				        	invalidcn = true;
				        } else {
				        	invalidcn = false;
				        }
					} 
        			if(invalidcn) {
        				JOptionPane.showMessageDialog(null, "enter 11 digit number");
        			}else {
        				frame.dispose();
                		orderFrame of = new orderFrame();
                		of.isVisible();
        			}
        		}
        	}
        });
        
        nextButton.setBounds(733, 571, 148, 44);
        frame.getContentPane().add(nextButton);
        nextButton.setOpaque(false);
        nextButton.setContentAreaFilled(false);
        nextButton.setBorderPainted(false);
        
        cancelButton = new JButton("");
        cancelButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		frame.dispose();
        		newOrder no= new newOrder();
        		no.isVisible();
        	}
        });
        cancelButton.setBounds(29, 571, 148, 44);
        frame.getContentPane().add(cancelButton);
        cancelButton.setOpaque(false);
        cancelButton.setContentAreaFilled(false);
        cancelButton.setBorderPainted(false);
        
        JLabel lblNewLabel = new JLabel("New label");
        lblNewLabel.setBounds(0, 0, 905, 640);
        lblNewLabel.setIcon(new ImageIcon("C:\\Users\\acer\\eclipse-workspace\\EclipseFIle\\images\\2 (Custom).png"));
        frame.getContentPane().add(lblNewLabel);
        frame.setVisible(true);
	}
}
