package main;

import java.awt.Dimension;
import java.awt.EventQueue;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.ActionEvent;

public class orderFrame extends JFrame {
	
	private JFrame frame;
	private JPanel contentPane;
	//array that has the item names and prices from the menu of dog feeds
	static String items1[] = { 
			"Top Breed Adult              ",
			"Pedigree Adult               ",
			"Pedigree Pro High Protein    ",
			"Pedigree Puppy               ",
			"PowerDog Adult Lamb          ",
			"Derby Prime Chunks Real Beef ",
			"Araton Dog Food Junior       ",
			"Sul Re Gae Chicken Flavor    "};
	static double itemsPrice1[] = { 102, 162, 224, 195, 164, 125, 179, 115 };
	
	//array that has the item names and prices from the menu of bird/fish feeds
	static String items2[] = { 
			"Micro/SmaII SW (1000 pcs.)   ", 
			"Medium sw (1000 pcs.)        ", 
			"Large SW (1000 pcs.)         ",
			"jumbo sw (1000 pcs.)         ", 
			"SW any sizes (per piece)     ", 
			"Dubia Sub-Adults             ", 
			"Dubia colony                 ",
			"Madagascar Hissing Cockroach "};
	static double itemsPrice2[] = { 250, 300, 350, 400, 0.5, 500, 5, 40 };
	
	//array that has the item names and prices from the menu of cat feeds
	static String items3[] = { 
			"Dixie Tuna Flavor            ", 
			"Meow Mix Original Choice     ", 
			"Azoi Cat Pure Organic Food   ",
			"Pet Plus Feline Gourmet      ", 
			"PowerCat Fresh Ocean Tuna    ", 
			"Cat Food for Kitten          ",
			"Country Value Cat Food       "};
	static double itemsPrice3[] = { 160, 176, 190, 79, 220, 156, 130 };
	static double bill;
	static ArrayList<String> itemName = new ArrayList<String>();
	static ArrayList<String> itemQuantity = new ArrayList<String>();
	static ArrayList<String> itemPrice = new ArrayList<String>();
	
	/**
	 * Launch the application.
	 */
	public static void main() {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					orderFrame frame = new orderFrame();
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
	public orderFrame() {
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
        		orderDog od= new orderDog();
        		od.isVisible();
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
        		orderBird ob= new orderBird();
        		ob.isVisible();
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
        		orderCat oc= new orderCat();
        		oc.isVisible();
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
        		customerInfo ci= new customerInfo();
        		ci.isVisible();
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
