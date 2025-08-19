package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import File.*;


public class registerPage extends JFrame implements ActionListener{
	Font font20 =  new Font("cambira",Font.BOLD,20);
	
	JLabel userNameLabel,passwordLabel;
	JTextField userNameField;
	JPasswordField passwordField;
	JButton registerButton;
	
	public registerPage(){
		super("REGISTER PAGE");
		this.setSize(500,600);
		this.setIconImage(new ImageIcon("./Resources/Icon/frameIcon.jpg").getImage());
		this.setLayout(null);
		
		//USER NAME LABEL
		userNameLabel = new JLabel("USER NAME");
		userNameLabel.setBounds(200,100,200,40);
		userNameLabel.setFont(font20);
		this.add(userNameLabel);
		
		//userName Field
		userNameField = new JTextField();
		userNameField.setBounds(200,150,200,40);
		userNameField.setFont(font20);
		this.add(userNameField);
		
		//PASSWORD LABEL
		passwordLabel = new JLabel("PASSWORD");
		passwordLabel.setBounds(200,200,200,40);
		passwordLabel.setFont(font20);
		this.add(passwordLabel);
		
		//PASSWARD FIELD;
		passwordField = new JPasswordField();
		passwordField.setBounds(200,250,200,40);
		passwordField.setFont(font20);
		passwordField.setEchoChar('*');
		this.add(passwordField);
		
		//REGISTER BUTTON
		registerButton = new JButton("REGISTER");
		registerButton.setBounds(200,300,200,40);
		registerButton.setFont(font20);
		registerButton.addActionListener(this);
		this.add(registerButton);
		
		this.setVisible(true);
	}
	public void actionPerformed(ActionEvent e){
		if(registerButton == e.getSource()){
			String userName = userNameField.getText();
			String pasword = new String(passwordField.getPassword());
			FileIO.addUser(userName,pasword);
			JOptionPane.showMessageDialog(this,"REGISTRATION COMPLETE");
		}
	}
	
	
}