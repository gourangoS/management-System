package GUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

import Information.Contact;
import Informationlist.*;
import File.*;

public class ContactManagePage extends JFrame implements ActionListener{
	Font titelFont = new Font("cambria",Font.BOLD,25);
	Font font15 = new Font("cambria",Font.BOLD,15);
	
	
	JLabel titel,idLabel;
	JTextField idField,personNameField,ageField,genderField,mobileNumberField;
	JTextField searchTextField,deletTextField;
	JButton addButton,updateButton,searchButton,deletButton,clearButton,showAllButton,backButton;
	JTextArea textArea;
	
	Contactlist contactlist = new Contactlist(1000);


	
	public ContactManagePage(){
		super("THE CONTACT MANAGEMENT SYSTEM");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(1000,900);
		this.setLocation(400,100);
		this.setLayout(null);
		this.getContentPane().setBackground(new Color(13,255,233));
		
		FileIO.loadContact(contactlist);
		
		int x = 100;
		int y = 40;
		
		//              TITLE LEBALE
		titel = new JLabel("CONTACT MANAGEMENT");
		titel.setBounds(50,0,300,40);
		titel.setFont(titelFont);
		this.add(titel);
		 
		 //              SUB TITEL
		 JLabel subTitel = new JLabel("CONTACT INFORMATION");
		 subTitel.setBounds(300,60,320,40);
		 subTitel.setFont(new Font("Cambria",Font.BOLD,25));
		 this.add(subTitel);
		 
		 
		 
		//               ID LABEL
		idLabel = new JLabel("PERSON ID");
		idLabel.setBounds(15,x,200,40);
		idLabel.setFont(font15);
		this.add(idLabel);
		
		//               ID FIELD
		idField = new JTextField();
		idField.setBounds(15,x+=y,200,40);
		idField.setFont(font15);
		this.add(idField );
		
		
		//              NAME LABEL
		JLabel nameLabel = new JLabel("PERSON NAME");
		nameLabel.setBounds(15,x+=y,200,40);
		nameLabel.setFont(font15);
		this.add(nameLabel);
		
		//              NAME TEXT FIELD
		personNameField = new JTextField();
		personNameField.setBounds(15,x+=y,200,40);
		personNameField.setFont(font15);
		this.add(personNameField);
		
		
		//              GENDE LABEL
		JLabel genderLabel = new JLabel("GENDER");
		genderLabel.setBounds(15,x+=y,200,40);
		genderLabel.setFont(font15);
		this.add(genderLabel);
		
		//              GENDER TEX FEID
		genderField = new JTextField();
		genderField.setBounds(15,x+=y,200,40);
		genderField.setFont(font15);
		this.add(genderField);
		
		//              AGE LABEL
		JLabel ageLabel = new JLabel("AGE");
		ageLabel.setBounds(15,x+=y,200,40);
		ageLabel.setFont(font15);
		this.add(ageLabel);
		
		//              AGE TEXT FEILD
		ageField = new JTextField();
		ageField.setBounds(15,x+=y,200,40);
		ageField.setFont(font15);
		this.add(ageField);
		
		//              MOBILE NUMBER LABEL
		JLabel mobileNumberLabel = new JLabel("MOBILE NUMBER");
		mobileNumberLabel.setBounds(15,x+=y,200,40);
		mobileNumberLabel.setFont(font15);
		this.add(mobileNumberLabel);
		
		//              MOBILE NUMBER TEXT FIELD
		mobileNumberField = new JTextField();
		mobileNumberField.setBounds(15,x+=y,200,40);
		this.add(mobileNumberField);
		
		//               ADD BUTTON
		addButton = new JButton("ADD");
		addButton.setBounds(15,x+=y,200,40);
		addButton.setFont(font15);
		addButton.setBackground(Color.BLUE);
		addButton.setBackground(Color.GREEN);
		addButton.addActionListener(this);
		this.add(addButton);
		
		//   updateButton
		updateButton = new JButton("UPDATE");
		updateButton.setBounds(20,x+=y,200,30); //X,Y,W,H
		updateButton.setBackground(Color.BLUE);
		updateButton.setForeground(Color.WHITE);
		updateButton.setFont(font15);
		updateButton.addActionListener(this);
		this.add(updateButton);
		
		// BACK BUTTON
	    backButton = new JButton("BACK");
		backButton.setBounds(20,x+=y,200,30);
		backButton.setFont(font15);
		backButton.setForeground(Color.WHITE);
		backButton.setForeground(Color.BLUE);
		backButton.addActionListener(this);
		this.add(backButton);   
		
		
		//        DISPLA CONTACT//  ///TEXT AREA
		textArea = new JTextArea();
		//textArea.setBounds(230,120,460,470);
		textArea.setFont(font15);
		textArea.setEditable(false);
		//this.add(textArea);
		textArea.setText(contactlist.getAllString());
		 
		JScrollPane jsp = new JScrollPane(textArea);
		jsp.setBounds(230,120,460,470);
		this.add(jsp);
		
		
		
		x=100;
		y=40;
		
		//         CONTACT SEARCH LABEL
		JLabel searchLabel = new JLabel("SEARCH CONTACT BY ID");
		searchLabel.setBounds(700,x,200,30);
		searchLabel.setFont(font15);
		this.add(searchLabel);
		
		//         SEARCH TEXT FIELD 
		searchTextField = new JTextField();
		searchTextField.setBounds(700,x+=y,200,30);
		searchTextField.setFont(font15);
		this.add(searchTextField);
		
		//         SEARCH BUTTON
		searchButton = new JButton("SEARCH");
		searchButton.setBounds(700,x+=y,200,30);
		searchButton.setBackground(Color.GREEN);
		searchButton.setFont(font15);
		searchButton.addActionListener(this);
		this.add(searchButton);
		
		//         DELET LABEL
		JLabel deletLabel = new JLabel("DELET CONTACT BY ID");
		deletLabel.setBounds(700,x+=y,200,30);
		deletLabel.setFont(font15);
		this.add(deletLabel);
		
		//        DELET TEXT FIELD
		deletTextField = new JTextField();
		deletTextField.setBounds(700,x+=y,200,30);
		deletTextField.setFont(font15);
		this.add(deletTextField);
		
		//        DELET BUTTON
		deletButton = new JButton("DELET");
		deletButton.setBounds(700,x+=y,200,30);
		deletButton.setBackground(Color.RED);
		deletButton.setFont(font15);
		deletButton.addActionListener(this);
		this.add(deletButton);
		
		//       SHOWALL BUTTON
		showAllButton = new JButton("SHOWALL");
		showAllButton.setBounds(700,500,200,30);
		showAllButton.setFont(font15);
		showAllButton.setBackground(Color.GREEN);
		showAllButton.addActionListener(this);
		this.add(showAllButton);
		
		//     CLEAR BUTTON
		
		clearButton = new JButton("CLEARALL");
		clearButton.setBounds(700,600,200,30);
		clearButton.setFont(font15);
		clearButton.setBackground(Color.GREEN);
		clearButton.addActionListener(this);
		this.add(clearButton);
		
	    this.setVisible(true);
	}
	
	public void actionPerformed(ActionEvent e){
		///USER INPUT 
		if(addButton == e.getSource()){
			System.out.println("Add Clicked");
			String id = idField.getText();
			String personName = personNameField.getText();
			String gender = genderField.getText();
			String mobileNumber =mobileNumberField.getText();
			int age = Integer.parseInt(ageField.getText());
           
			Contact c = contactlist.getById(id);
			if(c==null){
				Contact newContaact = new Contact(personName,id,gender,age,mobileNumber);
				contactlist.insert(newContaact);
				FileIO.saveContact(newContaact);
				textArea.setText(contactlist.getAllString());
				
		    }
			else{
				JOptionPane.showMessageDialog(this," ID Already Used","ID ERROR",JOptionPane.WARNING_MESSAGE);
			}
			
		}
		else if(updateButton == e.getSource()){
			System.out.println("ADD SUCCESSFUL");
		}
		else if(backButton == e.getSource()){
			HomePage homePage = new HomePage();
			setVisible(false);
		}
		else if(searchButton==e.getSource()){
			System.out.println("SEARCH CLICKED");
			String id = searchTextField.getText();
			Contact c = contactlist.getById(id);
			//FileIO.loadContact(c);
		if(c!=null){
			//contactlist.getById(id);
			textArea.setText(c.getContactAsString());
			
		}
		else {
			JOptionPane.showMessageDialog(this,"NO CONTACT FOUND BY THIS ID","SEARCH STATUS",JOptionPane.ERROR_MESSAGE);
			
		}
	}
			else if(deletButton == e.getSource()){
				System.out.println("DELETED");
			    String id = deletTextField.getText();
			    Contact c = contactlist.getById(id);
			if(c!=null){
				int option = JOptionPane.showConfirmDialog(this,"ARE YOU SURE TO DELET IT?");
				if(option==JOptionPane.YES_OPTION){
					contactlist.removeById(id);
				    textArea.setText(contactlist.getAllString());
				}
			}
			else {
			JOptionPane.showMessageDialog(this,"NO REMOVE CONTACT BY THIS ID","DELET",JOptionPane.ERROR_MESSAGE);
			
		    }
		}
		else if(showAllButton==e.getSource()){
			System.out.println("SHOW ALL");
			textArea.setText(contactlist.getAllString());
			
		}
		else if(clearButton==e.getSource()){
			System.out.println("CLEAR BUTTON CLIKED");
			textArea.setText("ALL CLEAR ");
		}
		
	
    }
}