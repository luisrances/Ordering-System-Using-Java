package main;

import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;

public class cashierAccounts extends JFrame {

	private JFrame frame;
	private JTextField cashierIndex;
	int inputted_cashierIndex;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					cashierAccounts frame = new cashierAccounts();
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
	public cashierAccounts() {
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
        textArea.setFont(new Font("Arial", Font.PLAIN, 20));
        textArea.setEditable(false);
        textArea.setBounds(139, 117, 627, 437);
        scrollPane.setBounds(92, 206, 486, 309);
        frame.getContentPane().add(scrollPane);
        scrollPane.setViewportView(textArea);
        try {
            for (int i=0; i<login.cUsername.size(); i++) {
            	textArea.setText(textArea.getText()+"CASHIER [ "+(i+1)+" ]\n");
            	textArea.setText(textArea.getText()+"\tusername: "+login.cUsername.get(i)+"\n");
            	textArea.setText(textArea.getText()+"\tpassword: "+login.cPassword.get(i)+"\n");
    		}
        } catch (Exception e1) {
            System.out.println("An error occurred.");
        }
        
        cashierIndex = new JTextField();
        cashierIndex.setFont(new Font("Arial", Font.PLAIN, 40));
        cashierIndex.setColumns(10);
        cashierIndex.setBounds(632, 403, 240, 64);
        frame.getContentPane().add(cashierIndex);
        
        JPanel panel = new JPanel();
        frame.getContentPane().add(panel);
        frame.setSize(922, 680);
        frame.setVisible(true);
        
        JButton backButton = new JButton("");
        backButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		frame.dispose();
				adminCategory ac = new adminCategory();
				ac.isVisible();
        	}
        });
        backButton.setBounds(377, 571, 152, 42);
        backButton.setOpaque(false);
        backButton.setContentAreaFilled(false);
        backButton.setBorderPainted(false);
        frame.getContentPane().add(backButton);
        
        JButton add = new JButton("");
        add.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		boolean invalid=false;
        		String a = cashierIndex.getText();
        		
                if (a.isBlank()) {
                	JOptionPane.showMessageDialog(null, "empty cashier index");
                } else {
                	String username = JOptionPane.showInputDialog("Enter your username:");
                    String password = JOptionPane.showInputDialog("Enter your password:");
                    for (char c : password.toCharArray()) {
    			        if (!Character.isDigit(c)) {
    			        	invalid = true;
    			        } else if (password.length() != 4) {
    			        	invalid = true;
    			        } else {
    			        	invalid = false;
    			        }
    				}
                    if (username.isEmpty() || password.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Username or password cannot be blank.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    } else if (invalid) {
                    	JOptionPane.showMessageDialog(null, "Enter a valid password", "Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                    	inputted_cashierIndex = Integer.parseInt(a)-1;
                    	
                    	if (inputted_cashierIndex>=login.cUsername.size()) {
                    		// Add the username and password to the ArrayLists
                        	login.cUsername.add(username);
                            login.cPassword.add(password);
                            
                            JOptionPane.showMessageDialog(null, "cashier added");
                            frame.dispose();
            				adminCategory ac = new adminCategory();
            				ac.isVisible();	
                    	} else {
                    		for (int i=0; i<login.cUsername.size();i++) {
                            	if (inputted_cashierIndex==i) {
                            		login.cUsername.set(i, username);
                            		login.cPassword.set(i, password);
                            		JOptionPane.showMessageDialog(null, "cashier updated");
                                    frame.dispose();
                    				adminCategory ac = new adminCategory();
                    				ac.isVisible();	
                                } 
                            }
                    	}
                    }
                }
                
        	}
        });
        add.setOpaque(false);
        add.setContentAreaFilled(false);
        add.setBorderPainted(false);
        add.setBounds(673, 232, 152, 42);
        frame.getContentPane().add(add);
        
        JButton remove = new JButton("");
        remove.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		try {
        			boolean invalid=false;
            		String a = cashierIndex.getText();
                    if (a.isBlank()) {
                    	throw new Exception("empty cashier index");
                    } else {
    					for (char c : a.toCharArray()) {
    						if (!Character.isDigit(c)) {
    							invalid = true;
    						} else {
    							invalid = false;
    						}
    					}
    	                inputted_cashierIndex = Integer.parseInt(a)-1;
    					if (invalid) {
    						throw new Exception("enter numbers only");
    					} else if (inputted_cashierIndex<0) {
    						throw new Exception("numbers less than 1 are not applicable");
    	                } else if (inputted_cashierIndex>login.cUsername.size()) {
    	                	throw new Exception("invalid index");
    	                } else {
    	                	JOptionPane.showMessageDialog(null, "cashier removed");
    	                    login.cUsername.remove(inputted_cashierIndex);
    	                    login.cPassword.remove(inputted_cashierIndex);
    	                    frame.dispose();
    	    				adminCategory ac = new adminCategory();
    	    				ac.isVisible();
    	                }
                    }
        		}catch (Exception e1) {
        			JOptionPane.showMessageDialog(null, e1.getLocalizedMessage());
        		}
        	}
        });
        remove.setOpaque(false);
        remove.setContentAreaFilled(false);
        remove.setBorderPainted(false);
        remove.setBounds(673, 299, 152, 42);
        frame.getContentPane().add(remove);
        
        JLabel lblNewLabel = new JLabel("New label");
        lblNewLabel.setBounds(0, 0, 905, 640);
        lblNewLabel.setIcon(new ImageIcon("C:\\Users\\acer\\eclipse-workspace\\EclipseFIle\\images\\cashier accounts (Custom).png"));
        frame.getContentPane().add(lblNewLabel);
        frame.setVisible(true);
	}
}
