package main;

import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.awt.event.ActionEvent;

public class receiptFrame extends JFrame {
	
	private JFrame frame;
	private JPanel contentPane;
	static SimpleDateFormat dateFormat = new SimpleDateFormat("MMMM/dd/yyyy hh:mm a");
	
	/**
	 * Launch the application.
	 */
	public static void main() {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					receiptFrame frame = new receiptFrame();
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
	public receiptFrame() {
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
        textArea.setFont(new Font("Lucida Console", Font.PLAIN, 12));
        textArea.setEditable(false);
        textArea.setBounds(139, 117, 627, 437);
        scrollPane.setBounds(204, 159, 496, 342);
        frame.getContentPane().add(scrollPane);
        scrollPane.setViewportView(textArea);
        try {
			Date date = new Date();
			String formattedDate = dateFormat.format(date);
			textArea.setText(textArea.getText()+"======================================================================\n");
			textArea.setText(textArea.getText()+"                               RECEIPT\n");
			textArea.setText(textArea.getText()+"======================================================================\n");
			textArea.setText(textArea.getText()+"                              @FMC Feeds@\n");
			textArea.setText(textArea.getText()+"            Centennial 2, Pinagbuhatan, Pasig, Metro Manila\n");
			textArea.setText(textArea.getText()+"                           Tel. No. 946383\n");
			textArea.setText(textArea.getText()+"======================================================================\n");
			textArea.setText(textArea.getText()+"\t\t\t   "+formattedDate);
			textArea.setText(textArea.getText()+"\nname    :"+customerInfo.inputted_name);
			textArea.setText(textArea.getText()+"\n"+"contact :"+customerInfo.inputted_contactNumber);
			textArea.setText(textArea.getText()+"\n"+"address :"+customerInfo.inputted_address);
			textArea.setText(textArea.getText()+"\n\n");
            double bill = 0;
            textArea.setText(textArea.getText()+"ORDER NAME"+ "                              QUANTITY"+ "        PRICE\n");
            for(int i=0;i<customerInfo.numberOfOrders;i++) {
            	textArea.setText(textArea.getText()+orderFrame.itemName.get(i));
            	textArea.setText(textArea.getText()+"\t\t"+orderFrame.itemQuantity.get(i));
            	textArea.setText(textArea.getText()+"\t\t"+orderFrame.itemPrice.get(i)+"\n");
            }
            String mybill = Double.toString(orderFrame.bill);
            textArea.setText(textArea.getText()+"\n======================================================================\n");
            textArea.setText(textArea.getText()+"HERE IS YOUR DUE:\t\t\t\t\t\t"+mybill);
            textArea.setText(textArea.getText()+"\nYOUR PAYMENT    :\t\t\t\t\t\t"+orderTally.customerpayment);
            textArea.setText(textArea.getText()+"\n*****************");
            textArea.setText(textArea.getText()+"\nCHANGE          :\t\t\t\t\t\t"+orderTally.customerchange);
            textArea.setText(textArea.getText()+"\n======================================================================\n");
            textArea.setText(textArea.getText()+"\nNOTE:\n");
            textArea.setText(textArea.getText()+"Kindly show this to the counter to complete your purchase\n");
        } catch (Exception e1) {
            System.out.println("An error occurred.");
        }
        
        JPanel panel = new JPanel();
        frame.getContentPane().add(panel);
        frame.setSize(922, 680);
        frame.setVisible(true);
        
        JButton saveButton = new JButton("");
        saveButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		//filewriter
        		try {
        			Date date = new Date();
        			String formattedDate = dateFormat.format(date);
                    FileWriter myWriter = new FileWriter("MYdata.txt", true);
                    PrintWriter writer =new PrintWriter(myWriter);
                    myWriter.write("\n======================================================================\n");
                    myWriter.write("\t\t\t   "+formattedDate);
                    myWriter.write("\nname    :"+customerInfo.inputted_name);
                    myWriter.write("\n"+"contact :"+customerInfo.inputted_contactNumber);
                    myWriter.write("\n"+"address :"+customerInfo.inputted_address);
                    myWriter.write("\n\n");
                    double bill = 0;
                    myWriter.write("ORDER NAME"+ "                              QUANTITY"+ "        PRICE\n");
                    for(int i=0;i<customerInfo.numberOfOrders;i++) {
                    	myWriter.write(orderFrame.itemName.get(i));
                    	myWriter.write("\t\t"+orderFrame.itemQuantity.get(i));
                    	myWriter.write("\t\t"+orderFrame.itemPrice.get(i)+"\n");
                    }
                    String mybill = Double.toString(orderFrame.bill);
                    myWriter.write("\n");
                    myWriter.write("HERE IS YOUR DUE:\t\t\t\t\t\t"+mybill);
                    myWriter.write("\n======================================================================\n");
                    myWriter.close();
                    System.out.println("\nSuccessfully wrote to the file.\n");
                    
                    orderFrame.itemQuantity.clear();
    				orderFrame.itemQuantity.clear();
    				orderFrame.itemQuantity.clear();
            		
    				customerInfo.numberOfOrders = 0;
            		frame.dispose();
            		newOrder no = new newOrder();
            		no.isVisible();
                } catch (IOException e1) {
                    System.out.println("An error occurred.");
                    e1.printStackTrace();
                }
        		
        		customerInfo.inputted_name = "";
        		customerInfo.inputted_contactNumber = "";
        		customerInfo.inputted_address = "";
        		
        	}
        });
        saveButton.setBounds(388, 576, 152, 42);
        saveButton.setOpaque(false);
        saveButton.setContentAreaFilled(false);
        saveButton.setBorderPainted(false);
        frame.getContentPane().add(saveButton);
        
        JLabel lblNewLabel = new JLabel("New label");
        lblNewLabel.setBounds(0, 0, 905, 640);
        lblNewLabel.setIcon(new ImageIcon("C:\\Users\\acer\\eclipse-workspace\\EclipseFIle\\images\\Receipt (Custom).png"));
        frame.getContentPane().add(lblNewLabel);
        frame.setVisible(true);
	}
}
