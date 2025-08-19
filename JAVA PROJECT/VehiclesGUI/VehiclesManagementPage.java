package VehiclesGUI;

import GUI.*;
import VehiclesEntity.Vehicle;
import VehiclesEntityList.*;
import VehiclesFile.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;


public class VehiclesManagementPage extends JFrame implements ActionListener{


    Font titelFont = new Font("cambria",Font.BOLD,20);
	Font font15 = new Font("cambria",Font.BOLD,15);
	
	
	JLabel titel,idLabel;
	JTextField customerIdField,vehicleTypeField,vehicleBrandField, vehicleRegCodeField, numberOfvehiclesField, rentTimeLimitField ,rentField,personIdField;
	JTextField searchTextField,deletTextField;
	JButton addButton,updateButton,searchButton,deletButton,clearButton,showAllButton,backButton;
	JTextArea textArea;
	
	VehicleList vehicleslist = new VehicleList(1000);
	
	
	public VehiclesManagementPage(){
		super("THE Vehicle Rental Management System");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(1000,900);
		this.setLocation(400,100);
		this.setLayout(null);
		this.getContentPane().setBackground(new Color(100,100,255));
		
		VehiclesFileIO.readVehicleInfo(vehicleslist);
		
		int x = 80;
		int y = 30;
		
		//              TITLE LEBALE
		titel = new JLabel("VEHICLE RENTAL INFORMATION");
		titel.setBounds(50,0,300,40);
		titel.setFont(titelFont);
		this.add(titel);
		 
		 //              SUB TITEL
		 JLabel subTitel = new JLabel("VEHICLES DETAILS");
		 subTitel.setBounds(315,60,320,40);
		 subTitel.setFont(new Font("Cambria",Font.BOLD,30));
		 this.add(subTitel);
		 
		 
		 
		
		
		//vichel type label 
		JLabel vehicleLabel = new JLabel("VEHICLES TYPE");
		vehicleLabel.setBounds(30,x,200,40);
		vehicleLabel.setFont(font15);
		this.add(vehicleLabel);
		
		//vichel type field
		vehicleTypeField = new JTextField();
		vehicleTypeField.setBounds(30,x+=y,200,40);
		vehicleTypeField.setFont(font15);
		this.add(vehicleTypeField);
		
		//vichel brand name
		JLabel vehicleBrandLabel = new JLabel("VEHICLE BRAND NAME");
		vehicleBrandLabel.setBounds(30,x+=y,200,40);
		vehicleBrandLabel.setFont(font15);
		this.add(vehicleBrandLabel);
		
		//vichel brand field 
		vehicleBrandField= new JTextField();
		vehicleBrandField.setBounds(30,x+=y,200,40);
		vehicleBrandField.setFont(font15);
		this.add(vehicleBrandField);
		
		//vichel registration code label 
		JLabel vehicleRegCodeLabel = new JLabel("REGISTRATION CODE");
        vehicleRegCodeLabel.setBounds(30, x += y, 200, 40);
        vehicleRegCodeLabel.setFont(font15);
        this.add(vehicleRegCodeLabel);

		
		//vichel registration code field 
		vehicleRegCodeField= new JTextField();
		vehicleRegCodeField.setBounds(30,x+=y,200,40);
		vehicleRegCodeField.setFont(font15);
		this.add(vehicleRegCodeField);
		
		//rent 
		JLabel rentLabel = new JLabel("VEHICLE RENT");
		rentLabel.setBounds(30,x+=y ,200,40);
		rentLabel.setFont(font15);
		this.add(rentLabel);
		
		//rent feild
		rentField = new JTextField();
		rentField.setBounds(30,x+=y,200,40);
		rentField.setFont(font15);
		this.add(rentField);
		
		//rent time label 
		JLabel rentTimeLimitLabel =  new JLabel("RENT TIME LIMIT");
		rentTimeLimitLabel.setBounds(30,x+=y,200,40);
		rentTimeLimitLabel.setFont(font15);
		this.add(rentTimeLimitLabel);
		
		//rent time field
		rentTimeLimitField = new JTextField();
		rentTimeLimitField.setBounds(30,x+=y,200,40);
		rentTimeLimitField.setFont(font15);
		this.add(rentTimeLimitField);
		
		//NUMBER OF VICHELS 
		JLabel numOfVehicleLabel = new JLabel("NUMBER OF VEHICLES");
        numOfVehicleLabel.setBounds(30, x += y, 200, 40);
        numOfVehicleLabel.setFont(font15);
        this.add(numOfVehicleLabel);

		numberOfvehiclesField = new JTextField();
		numberOfvehiclesField.setBounds(30,x+=y,200,40);
		numberOfvehiclesField.setFont(font15);
		this.add(numberOfvehiclesField);
		
		//person id label
		JLabel nationalIdLabel = new JLabel("NATIONAL ID");
		nationalIdLabel.setBounds(30,x+=y,200,40);
		nationalIdLabel.setFont(font15);
		this.add(nationalIdLabel);
		
		//personId Field
		personIdField = new JTextField();
		personIdField.setBounds(30,x+=y,200,40);
		personIdField.setFont(font15);
		this.add(personIdField);
		
		
		
		
		//               ADD BUTTON
		addButton = new JButton("ADD");
		addButton.setBounds(30,x+=y,200,40);
		addButton.setFont(font15);
		addButton.setBackground(Color.CYAN);
		addButton.setBackground(Color.GREEN);
		addButton.addActionListener(this);
		this.add(addButton);
		
		//   updateButton
		updateButton = new JButton("UPDATE");
		updateButton.setBounds(30,x+=y+20,200,30); //X,Y,W,H
		updateButton.setBackground(Color.MAGENTA);
		updateButton.setForeground(Color.WHITE);
		updateButton.setFont(font15);
		updateButton.addActionListener(this);
		this.add(updateButton);
		
		
		
		//        DISPLA Customer//  ///TEXT AREA
		textArea = new JTextArea();
		textArea.setBounds(235,100,460,500);
		textArea.setFont(font15);
		textArea.setEditable(false);
		//this.add(textArea);
		textArea.setText(vehicleslist.getAllVehicleString());
		JScrollPane jsp = new JScrollPane(textArea);
		jsp.setBounds(235,100,460,500);
		this.add(jsp);
		
		
		
		
		x=80;
		y=40;
		
		//        Customer SEARCH LABEL
		JLabel searchLabel = new JLabel("SEARCH BY REGISTRAION CODE");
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
		searchButton.setBackground(Color.CYAN);
		searchButton.setFont(font15);
		searchButton.addActionListener(this);
		this.add(searchButton);
		
		//         DELET LABEL
		JLabel deletLabel = new JLabel("DELET VEHICLE BY REGISTRATION ");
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
		deletButton.setBackground(Color.CYAN);
		deletButton.setFont(font15);
		deletButton.addActionListener(this);
		this.add(deletButton);
		
		//       SHOWALL BUTTON
		showAllButton = new JButton("SHOWALL");
		showAllButton.setBounds(700,450,200,30);
		showAllButton.setFont(font15);
		showAllButton.setBackground(Color.YELLOW);
		showAllButton.addActionListener(this);
		this.add(showAllButton);
		
		//     CLEAR BUTTON
		
		clearButton = new JButton("CLEARALL");
		clearButton.setBounds(700,550,200,30);
		clearButton.setFont(font15);
		clearButton.setBackground(Color.YELLOW);
		clearButton.addActionListener(this);
		this.add(clearButton);
		
		// BACK BUTTON
	    backButton = new JButton("BACK");
		backButton.setBounds(700,600,200,30);
		backButton.setFont(font15);
		backButton.setForeground(Color.WHITE);
		backButton.setForeground(Color.BLACK);
		backButton.addActionListener(this);
		this.add(backButton);   
		
		
		
		
	    this.setVisible(true);
	}
	
	public void actionPerformed(ActionEvent e){
		///USER INPUT 
		if(addButton == e.getSource()){
			System.out.println("add clicked");
			String vehicleType = vehicleTypeField.getText();
			String vehicleBrand= vehicleBrandField.getText();
			String vehicleRegCode = vehicleRegCodeField.getText();
			String  nationalId = personIdField.getText();
			double rent= Double.parseDouble(rentField.getText());
			double rentTime = Double.parseDouble(rentTimeLimitField.getText());
			int numberOfvehicles= Integer.parseInt(numberOfvehiclesField.getText());
			
			Vehicle v = vehicleslist.getByVehicleRegistrationCode(vehicleRegCode);
			if(v==null){
				Vehicle newVehicle = new Vehicle(vehicleType,vehicleBrand,vehicleRegCode,rent,rentTime,numberOfvehicles,nationalId);
				vehicleslist.insert(newVehicle);
				VehiclesFileIO.saveVehiclesInfo(newVehicle);
				textArea.setText(vehicleslist.getAllVehicleString());
				
			}
			else{
				JOptionPane.showMessageDialog(this," REGISTRATION CODE Already Used","REGISTRATION CODE ERROR",JOptionPane.WARNING_MESSAGE);
			}
		
	
    }
	else if(updateButton==e.getSource()){
		System.out.println("ADD SUCCESSFUL");
	}
	else if (backButton == e.getSource()){
		HomePage homepage = new HomePage(); 
		setVisible(false);
	}
	else if(searchButton==e.getSource()){
		System.out.println("SEARCH CLICK");
		String vehicleRegCode= searchTextField.getText();
		Vehicle v = vehicleslist.getByVehicleRegistrationCode(vehicleRegCode);
		if(v!=null){
			
			textArea.setText(v.getVehicleDetails());
		}
		else{
			JOptionPane.showMessageDialog(this,"NO VEHICLE FOUND BY THIS REGISTRATION CODE","SEARCH STATUS",JOptionPane.ERROR_MESSAGE);
		}
	}
	else if(deletButton==e.getSource()){
		System.out.println("DELETED");
		String vehicleRegCode= deletTextField.getText();
		Vehicle v = vehicleslist.getByVehicleRegistrationCode(vehicleRegCode);
		if(v!=null){
			int option = JOptionPane.showConfirmDialog(this,"ARE YOU SURE TO DELET IT?");
				if(option==JOptionPane.YES_OPTION){
					vehicleslist.removeByVehicleRegistrationCode(vehicleRegCode);
				    textArea.setText(vehicleslist.getAllVehicleString());
				}
			}
			else {
			JOptionPane.showMessageDialog(this,"NO REMOVE VICHEL BY THIS REGESTRATION","DELET",JOptionPane.ERROR_MESSAGE);
			
		    }
		}
	else if(showAllButton== e.getSource()){
		System.out.println("SHOW ALL");
	    textArea.setText(vehicleslist.getAllVehicleString());
		
	
	}
	else if(clearButton== e.getSource()){
		System.out.println("clearall");
		textArea.setText("ALL CLEAR");
	}
	else if (backButton==e.getSource()){
		HomePage hmp = new HomePage();
		setVisible(false);
	}
}

}
