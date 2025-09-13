package main;

import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class adminCategory extends JFrame {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					adminCategory frame = new adminCategory();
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
	public adminCategory() {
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
        
        JButton stocksButton = new JButton("");
        stocksButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		frame.dispose();
        		adminStocks as= new adminStocks();
        		as.isVisible();
        	}
        });
        stocksButton.setBounds(95, 430, 287, 90);
        stocksButton.setOpaque(false);
        stocksButton.setContentAreaFilled(false);
        stocksButton.setBorderPainted(false);
        frame.getContentPane().add(stocksButton);
        
        JButton cashiersButton = new JButton("");
        cashiersButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		frame.dispose();
        		cashierAccounts ca= new cashierAccounts();
        		ca.isVisible();
        	}
        });
        cashiersButton.setBounds(530, 430, 287, 90);
        cashiersButton.setOpaque(false);
        cashiersButton.setContentAreaFilled(false);
        cashiersButton.setBorderPainted(false);
        frame.getContentPane().add(cashiersButton);
        
        JButton backButton = new JButton("");
        backButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		frame.dispose();
        		login l= new login();
        		l.isVisible();
        	}
        });
        backButton.setBounds(379, 571, 148, 44);
        frame.getContentPane().add(backButton);
        backButton.setOpaque(false);
        backButton.setContentAreaFilled(false);
        backButton.setBorderPainted(false);
        
        JLabel lblNewLabel = new JLabel("New label");
        lblNewLabel.setBounds(0, 0, 905, 640);
        lblNewLabel.setIcon(new ImageIcon("C:\\Users\\acer\\eclipse-workspace\\EclipseFIle\\images\\admin category (Custom).png"));
        frame.getContentPane().add(lblNewLabel);
        frame.setVisible(true);
	}

}
