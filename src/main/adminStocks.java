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

public class adminStocks extends JFrame {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					adminStocks frame = new adminStocks();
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
	public adminStocks() {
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
        
        JButton dogButton = new JButton("");
        dogButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		frame.dispose();
        		stocksDog sd= new stocksDog();
        		sd.isVisible();
        	}
        });
        dogButton.setBounds(60, 411, 200, 60);
        dogButton.setOpaque(false);
        dogButton.setContentAreaFilled(false);
        dogButton.setBorderPainted(false);
        frame.getContentPane().add(dogButton);
        
        JButton birdButton = new JButton("");
        birdButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		frame.dispose();
        		stocksBird sb= new stocksBird();
        		sb.isVisible();
        	}
        });
        birdButton.setBounds(353, 411, 200, 60);
        birdButton.setOpaque(false);
        birdButton.setContentAreaFilled(false);
        birdButton.setBorderPainted(false);
        frame.getContentPane().add(birdButton);
        
        JButton catButton = new JButton("");
        catButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		frame.dispose();
        		stocksCat sc= new stocksCat();
        		sc.isVisible();
        	}
        });
        catButton.setBounds(643, 411, 200, 60);
        catButton.setOpaque(false);
        catButton.setContentAreaFilled(false);
        catButton.setBorderPainted(false);
        frame.getContentPane().add(catButton);
        
        JButton backButton = new JButton("");
        backButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		frame.dispose();
        		adminCategory ac= new adminCategory();
        		ac.isVisible();
        	}
        });
        backButton.setBounds(379, 571, 148, 44);
        frame.getContentPane().add(backButton);
        backButton.setOpaque(false);
        backButton.setContentAreaFilled(false);
        backButton.setBorderPainted(false);
        
        JLabel lblNewLabel = new JLabel("New label");
        lblNewLabel.setBounds(0, 0, 905, 640);
        lblNewLabel.setIcon(new ImageIcon("C:\\Users\\acer\\eclipse-workspace\\EclipseFIle\\images\\categories (Custom).png"));
        frame.getContentPane().add(lblNewLabel);
        frame.setVisible(true);
	}

}
