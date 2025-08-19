package GUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import File.*;

public class UserLogin extends JFrame implements ActionListener {
	
	Font font20 = new Font("cambria",Font.BOLD,20);
	
	
	JLabel userNameLabel, passwardLabel;
	JPasswordField passwardField;
	JTextField userField;
	JButton LoginButton,registerButton;
	
	
	public UserLogin(){
		super("LOGIN PAGE");
		super.setSize(400,500);
		super.setDefaultCloseOperation(EXIT_ON_CLOSE);
		super.setIconImage(new ImageIcon("./Resources/Icon/frameIcon.jpg").getImage());
		super.setLayout(null);
		
		//User name Label
		userNameLabel = new JLabel("USER NAME");
		userNameLabel.setBounds(100,100,200,40);
		userNameLabel.setFont(font20);
		this.add(userNameLabel);
		
		//User Field
		userField = new JTextField();
		userField.setBounds(100,150,200,40);
		userField.setFont(font20);
		this.add(userField);
		
		//password lebel
		passwardLabel = new JLabel("PASSWORD");
		passwardLabel.setBounds(100,200,200,40);
		passwardLabel.setFont(font20);
		this.add(passwardLabel);
		
		//Passward Field
		passwardField = new JPasswordField();
		passwardField.setBounds(100,250,200,40);
		passwardField.setFont(font20);
		this.add(passwardField);
		
		//Login Button
		LoginButton = new JButton("Login");
		LoginButton.setBounds(100,300,200,40);
		LoginButton.setFont(font20);
		LoginButton.addActionListener(this);
		this.add(LoginButton);
		
		//Register Button 
		registerButton = new JButton("REGISTER");
		registerButton.setBounds(100,340,200,40);
		registerButton.setFont(font20);
		registerButton.addActionListener(this);
		this.add(registerButton);
		
		
		this.setVisible(true);
	}
	public void actionPerformed(ActionEvent e){
		if(LoginButton== e.getSource()){
			String userName = userField.getText();
			String passward = new String (passwardField.getPassword());
			if(FileIO.checkUser(userName,passward)){
				JOptionPane.showMessageDialog(this,"VALID INFORMATION" );
				HomePage homepage = new HomePage();
				this.setVisible(false);
			}
			else{
				JOptionPane.showMessageDialog(this,"INVALID USER NAME OR PASSWARD");
			}
				
			}
			else if(registerButton==e.getSource()){
				registerPage rpage = new registerPage();
			}
		   
		
	}
	 
	 
}

