package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;

public class stocksDog extends JFrame {

	private JFrame frame;
	private JTextField item1;
	private JTextField item2;
	private JTextField item3;
	private JTextField item4;
	private JTextField item5;
	private JTextField item6;
	private JTextField item7;
	private JTextField item8;
	static String[] sd = {"10", "10", "10", "10", "10", "10", "10", "10"};
    boolean invalidstock;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					stocksDog frame = new stocksDog();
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
	public stocksDog() {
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
        
        JButton backButton = new JButton("");
        backButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		frame.dispose();
        		adminStocks as= new adminStocks();
        		as.isVisible();
        	}
        });
        backButton.setBounds(32, 577, 148, 40);
        frame.getContentPane().add(backButton);
        backButton.setOpaque(false);
        backButton.setContentAreaFilled(false);
        backButton.setBorderPainted(false);
        
        JButton saveButton = new JButton("");
        saveButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		sd[0] = item1.getText();
        		sd[1] = item2.getText();
        		sd[2] = item3.getText();
        		sd[3] = item4.getText();
        		sd[4] = item5.getText();
        		sd[5] = item6.getText();
        		sd[6] = item7.getText();
        		sd[7] = item8.getText();
        		
        		for (String s : sd) {
        		    for (char c : s.toCharArray()) {
        		        if (!Character.isDigit(c)) {
        		        	invalidstock = true;
        		        } else if (s.length() > 4) {
    			        	invalidstock = true;
    			        } else {
    			        	invalidstock = false;
    			        }
        		    }
        		}
        		if(invalidstock) {
        			JOptionPane.showMessageDialog(null, "invalid stocks");
        		}
        		
        		if (sd[0].isBlank()) {
        			JOptionPane.showMessageDialog(null, "empty stocks on item 1");
        		} else if (sd[1].isBlank()) {
        			JOptionPane.showMessageDialog(null, "empty stocks on item 2");
        		} else if (sd[2].isBlank()) {
        			JOptionPane.showMessageDialog(null, "empty stocks on item 3");
        		} else if (sd[3].isBlank()) {
        			JOptionPane.showMessageDialog(null, "empty stocks on item 4");
        		} else if (sd[4].isBlank()) {
        			JOptionPane.showMessageDialog(null, "empty stocks on item 5");
        		} else if (sd[5].isBlank()) {
        			JOptionPane.showMessageDialog(null, "empty stocks on item 6");
        		} else if (sd[6].isBlank()) {
        			JOptionPane.showMessageDialog(null, "empty stocks on item 7");
        		} else if (sd[7].isBlank()) {
        			JOptionPane.showMessageDialog(null, "empty stocks on item 8");
        		} else {
            		JOptionPane.showMessageDialog(null, "stocks saved");
        		}
        	}
        });
        saveButton.setOpaque(false);
        saveButton.setContentAreaFilled(false);
        saveButton.setBorderPainted(false);
        saveButton.setBounds(730, 577, 148, 40);
        frame.getContentPane().add(saveButton);
        
        item1 = new JTextField();
        item1.setText(sd[0]);
        item1.setBounds(118, 278, 86, 31);
        frame.getContentPane().add(item1);
        item1.setColumns(10);
        item1.setFont(new Font("Arial", Font.PLAIN, 20));
        item1.setBorder(BorderFactory.createEmptyBorder());
        item1.setOpaque(false);
        
        item2 = new JTextField();
        item2.setText(sd[1]);
        item2.setColumns(10);
        item2.setBounds(315, 278, 86, 31);
        frame.getContentPane().add(item2);
        item2.setFont(new Font("Arial", Font.PLAIN, 20));
        item2.setBorder(BorderFactory.createEmptyBorder());
        item2.setOpaque(false);
        
        item3 = new JTextField();
        item3.setText(sd[2]);
        item3.setColumns(10);
        item3.setBounds(510, 278, 86, 31);
        frame.getContentPane().add(item3);
        item3.setFont(new Font("Arial", Font.PLAIN, 20));
        item3.setBorder(BorderFactory.createEmptyBorder());
        item3.setOpaque(false);
        
        item4 = new JTextField();
        item4.setText(sd[3]);
        item4.setColumns(10);
        item4.setBounds(701, 278, 86, 31);
        frame.getContentPane().add(item4);
        item4.setFont(new Font("Arial", Font.PLAIN, 20));
        item4.setBorder(BorderFactory.createEmptyBorder());
        item4.setOpaque(false);
        
        item5 = new JTextField();
        item5.setText(sd[4]);
        item5.setColumns(10);
        item5.setBounds(116, 478, 86, 31);
        frame.getContentPane().add(item5);
        item5.setFont(new Font("Arial", Font.PLAIN, 20));
        item5.setBorder(BorderFactory.createEmptyBorder());
        item5.setOpaque(false);
        
        item6 = new JTextField();
        item6.setText(sd[5]);
        item6.setColumns(10);
        item6.setBounds(313, 478, 86, 31);
        frame.getContentPane().add(item6);
        item6.setFont(new Font("Arial", Font.PLAIN, 20));
        item6.setBorder(BorderFactory.createEmptyBorder());
        item6.setOpaque(false);
        
        item7 = new JTextField();
        item7.setText(sd[6]);
        item7.setColumns(10);
        item7.setBounds(507, 478, 86, 31);
        frame.getContentPane().add(item7);
        item7.setFont(new Font("Arial", Font.PLAIN, 20));
        item7.setBorder(BorderFactory.createEmptyBorder());
        item7.setOpaque(false);
        
        item8 = new JTextField();
        item8.setText(sd[7]);
        item8.setColumns(10);
        item8.setBounds(701, 478, 86, 31);
        frame.getContentPane().add(item8);
        item8.setFont(new Font("Arial", Font.PLAIN, 20));
        item8.setBorder(BorderFactory.createEmptyBorder());
        item8.setOpaque(false);
        
        JLabel lblNewLabel = new JLabel("New label");
        lblNewLabel.setBounds(0, 0, 905, 640);
        lblNewLabel.setIcon(new ImageIcon("C:\\Users\\acer\\eclipse-workspace\\EclipseFIle\\images\\order dog stock (Custom).png"));
        frame.getContentPane().add(lblNewLabel);
        frame.setVisible(true);
	}
}
