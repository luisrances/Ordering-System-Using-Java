package main;

import java.awt.Dimension;
import java.awt.EventQueue;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class addOrder extends JFrame {
	
	private JFrame frame;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main() {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					addOrder frame = new addOrder();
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
	public addOrder() {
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
        
        JButton nomoreOrder = new JButton("");
        nomoreOrder.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		frame.dispose();
        		orderTally ot= new orderTally();
        		ot.isVisible();
        	}
        });
        nomoreOrder.setBounds(503, 358, 212, 56);
        frame.getContentPane().add(nomoreOrder);
        nomoreOrder.setOpaque(false);
        nomoreOrder.setContentAreaFilled(false);
        nomoreOrder.setBorderPainted(false);
        
        JButton addmoreOrder = new JButton("");
        addmoreOrder.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		frame.dispose();
        		orderFrame of= new orderFrame();
        		of.isVisible();
        	}
        });
        addmoreOrder.setBounds(185, 358, 212, 56);
        frame.getContentPane().add(addmoreOrder);
        addmoreOrder.setOpaque(false);
        addmoreOrder.setContentAreaFilled(false);
        addmoreOrder.setBorderPainted(false);
        
        JLabel lblNewLabel = new JLabel("New label");
        lblNewLabel.setBounds(0, 0, 905, 640);
        lblNewLabel.setIcon(new ImageIcon("C:\\Users\\acer\\eclipse-workspace\\EclipseFIle\\images\\7 (Custom).png"));
        frame.getContentPane().add(lblNewLabel);
        frame.setVisible(true);
	}

}
