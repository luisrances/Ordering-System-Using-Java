package main;

import java.awt.Dimension;
import java.awt.EventQueue;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class orderDog extends JFrame {
	
	private JFrame frame;
	private JPanel contentPane;
	private JTextField itemindex, quantity;
	int inputted_itemIndex, inputted_quantity;

	/**
	 * Launch the application.
	 */
	public static void main() {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					orderDog frame = new orderDog();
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
	public orderDog() {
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
        
        itemindex = new JTextField();
        itemindex.setFont(new Font("Tahoma", Font.PLAIN, 14));
        itemindex.setBounds(494, 554, 49, 27);
        frame.getContentPane().add(itemindex);
        itemindex.setColumns(10);
        
        quantity = new JTextField();
        quantity.setFont(new Font("Tahoma", Font.PLAIN, 14));
        quantity.setBounds(494, 592, 49, 27);
        frame.getContentPane().add(quantity);
        quantity.setColumns(10);
        
		JButton nextButton = new JButton("");
		nextButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String a = itemindex.getText();
					String b = quantity.getText();
					boolean notNumber = false;
					for (char c : a.toCharArray()) {
				        if (!Character.isDigit(c)) {
				        	notNumber = true;
				        }
					}
					for (char c : b.toCharArray()) {
				        if (!Character.isDigit(c)) {
				        	notNumber = true;
				        }
					}
					if (notNumber) {JOptionPane.showMessageDialog(null, "enter numbers only");}
					if (a.isBlank()) {
						JOptionPane.showMessageDialog(null, "empty item index");
					} else if (b.isBlank()) {
						JOptionPane.showMessageDialog(null, "empty quantity");
					} else {
						inputted_itemIndex = Integer.parseInt(a)-1;
						inputted_quantity = Integer.parseInt(b);
						if (inputted_itemIndex<0||inputted_quantity<=0) {
							JOptionPane.showMessageDialog(null, "number that are less than 1 are not applicable");
						} else if (inputted_itemIndex>7) {
							JOptionPane.showMessageDialog(null, "enter item index 1-8");
						} else {
							
							//stocksDog.sd[inputted_itemIndex] = Integer.toString(Integer.parseInt(stocksDog.sd[inputted_itemIndex])-inputted_quantity);
							if (Integer.parseInt(stocksDog.sd[inputted_itemIndex])-inputted_quantity<0) {
								JOptionPane.showMessageDialog(null, "unavailable stocks");
							} else {
								stocksDog.sd[inputted_itemIndex] = Integer.toString(Integer.parseInt(stocksDog.sd[inputted_itemIndex])-inputted_quantity);
								
								String name = orderFrame.items1[inputted_itemIndex];
								double price = inputted_quantity*orderFrame.itemsPrice1[inputted_itemIndex];
								orderFrame.bill += price;
								customerInfo.numberOfOrders=customerInfo.numberOfOrders+1;
								
								orderFrame.itemName.add(name);
								orderFrame.itemQuantity.add(Integer.toString(inputted_quantity));
								orderFrame.itemPrice.add(Double.toString(price));
								
								frame.dispose();
								addOrder ao = new addOrder();
								ao.isVisible();
							}
						}
					}
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "exception error");
				}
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
        		orderFrame of= new orderFrame();
        		of.isVisible();
        	}
        });
        backButton.setBounds(30, 575, 148, 44);
        frame.getContentPane().add(backButton);
        backButton.setOpaque(false);
        backButton.setContentAreaFilled(false);
        backButton.setBorderPainted(false);
        
        JTextArea txtrItemIndex = new JTextArea();
        txtrItemIndex.setFont(new Font("Cooper Black", Font.PLAIN, 18));
        txtrItemIndex.setOpaque(false);
        txtrItemIndex.setBackground(new Color(255, 255, 255));
        txtrItemIndex.setEditable(false);
        txtrItemIndex.setText("ITEM INDEX :");
        txtrItemIndex.setBounds(352, 558, 130, 22);
        frame.getContentPane().add(txtrItemIndex);
        
        JTextArea txtrEnterQuantity = new JTextArea();
        txtrEnterQuantity.setFont(new Font("Cooper Black", Font.PLAIN, 18));
        txtrEnterQuantity.setOpaque(false);
        txtrEnterQuantity.setBackground(new Color(255, 255, 255));
        txtrEnterQuantity.setEditable(false);
        txtrEnterQuantity.setText("QUANTITY  :");
        txtrEnterQuantity.setBounds(352, 591, 130, 22);
        frame.getContentPane().add(txtrEnterQuantity);
        
        JLabel lblNewLabel = new JLabel("New label");
        lblNewLabel.setBounds(0, 0, 905, 640);
        lblNewLabel.setIcon(new ImageIcon("C:\\Users\\acer\\eclipse-workspace\\EclipseFIle\\images\\order dogs (Custom).png"));
        frame.getContentPane().add(lblNewLabel);
        frame.setVisible(true);
	}
}
