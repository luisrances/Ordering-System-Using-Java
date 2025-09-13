package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextPane;
import javax.swing.JTextArea;
import java.awt.Font;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class orderTally extends JFrame {
	
	private JFrame frame;
	private JPanel contentPane;
	static boolean print_receipt;
	private JTextField payment;
	static double customerpayment, customerchange;

	/**
	 * Launch the application.
	 */
	public static void main() {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					orderTally frame = new orderTally();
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
	public orderTally() {
		frame = new JFrame();
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setPreferredSize(new Dimension(922, 680));
        frame.pack();
        frame.getContentPane().setLayout(null);
        
        JTextArea textArea = new JTextArea();
        textArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(textArea);
        JScrollBar scrollBar = new JScrollBar(JScrollBar.VERTICAL);
        scrollPane.setVerticalScrollBar(scrollBar);
        scrollBar.setBounds(769, 115, 17, 449);
        textArea.setFont(new Font("Lucida Console", Font.PLAIN, 15));
        textArea.setEditable(false);
        textArea.setBounds(139, 117, 627, 437);
        scrollPane.setBounds(35, 115, 559, 390);
        frame.getContentPane().add(scrollPane);
        scrollPane.setViewportView(textArea);
        textArea.setText(textArea.getText()+"==============================================================\n");
        textArea.setText(textArea.getText()+"ORDER NAME"+ "                      QUANTITY"+ "        PRICE");
        textArea.setText(textArea.getText()+"\n==============================================================\n");
        for(int i=0;i<customerInfo.numberOfOrders;i++) {
            textArea.setText(textArea.getText()+orderFrame.itemName.get(i));
            textArea.setText(textArea.getText()+"\t"+orderFrame.itemQuantity.get(i));
            textArea.setText(textArea.getText()+"\t\t"+orderFrame.itemPrice.get(i)+"\n");
        }
        
        
        JTextArea total = new JTextArea();
        total.setEditable(false);
        total.setBounds(638, 150, 235, 55);
        frame.getContentPane().add(total);
        total.setFont(new Font("Arial", Font.PLAIN, 40));
        String mybill = Double.toString(orderFrame.bill);
        total.setText(total.getText()+mybill);
        
        payment = new JTextField();
        payment.setBackground(new Color(249, 221, 186));
        payment.setFont(new Font("Arial", Font.PLAIN, 40));
        payment.setColumns(10);
        payment.setBorder(BorderFactory.createEmptyBorder());
        payment.setOpaque(false);
        payment.setBounds(638, 250, 235, 61);
        frame.getContentPane().add(payment);
        //this needs to be in a button
        //customerpayment = Double.parseDouble(payment.getText());
        
        final JTextArea change = new JTextArea();
        change.setBounds(638, 453, 235, 55);
        frame.getContentPane().add(change);
        change.setFont(new Font("Arial", Font.PLAIN, 40));
        
        
        JPanel panel = new JPanel();
        frame.getContentPane().add(panel);
        frame.setSize(922, 680);
        frame.setVisible(true);
        
        JButton nextButton = new JButton("");
        nextButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		print_receipt=true;
        		frame.dispose();
        		receiptFrame rf= new receiptFrame();
        		rf.isVisible();
        	}
        });
        nextButton.setBounds(730, 575, 148, 44);
        frame.getContentPane().add(nextButton);
        nextButton.setOpaque(false);
        nextButton.setContentAreaFilled(false);
        nextButton.setBorderPainted(false);
        
        JButton backButton = new JButton("");
        backButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		frame.dispose();
        		addOrder ao= new addOrder();
        		ao.isVisible();
        	}
        });
        backButton.setBounds(31, 575, 148, 44);
        frame.getContentPane().add(backButton);
        backButton.setOpaque(false);
        backButton.setContentAreaFilled(false);
        backButton.setBorderPainted(false);
        
        JButton calculate = new JButton("");
        calculate.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		customerpayment = Double.parseDouble(payment.getText());
        		customerchange = customerpayment-orderFrame.bill;
                change.setText(change.getText()+customerchange);
        	}
        });
        calculate.setOpaque(false);
        calculate.setContentAreaFilled(false);
        calculate.setBorderPainted(false);
        calculate.setBounds(671, 343, 171, 44);
        frame.getContentPane().add(calculate);
        
        JLabel lblNewLabel = new JLabel("New label");
        lblNewLabel.setBounds(0, 0, 905, 640);
        lblNewLabel.setIcon(new ImageIcon("C:\\Users\\acer\\eclipse-workspace\\EclipseFIle\\images\\order tally (Custom).png"));
        frame.getContentPane().add(lblNewLabel);
        frame.setVisible(true);
	}
}
