package GUI;
import VehiclesGUI.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class HomePage extends JFrame implements ActionListener{
	Font font20= new Font("cambria",Font.BOLD,20);
	
	JButton contactMangeButton,vichelManageButton;
	
	public HomePage(){
		super("HOME PAGE");
		this.setSize(500,500);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		super.setIconImage(new ImageIcon("./Resources/Icon/frameIcon.jpg").getImage());
		super.setLayout(null);
		
		contactMangeButton = new JButton("CONTAACT MANAGE");
		contactMangeButton.setBounds(130,200,250,50);
		contactMangeButton.setFont(font20);
		contactMangeButton.addActionListener(this);
		this.add(contactMangeButton);
		
		vichelManageButton = new JButton("VICHELS MANAGE");
		vichelManageButton.setBounds(130,150,200,50);
		vichelManageButton.setFont(font20);
		vichelManageButton.addActionListener(this);
		this.add(vichelManageButton);
		
		this.setVisible(true);
	}
	
	public void actionPerformed(ActionEvent e){
		if(contactMangeButton==e.getSource()){
			ContactManagePage cmp = new ContactManagePage();
			this.setVisible(false);
		}
		else if(vichelManageButton==e.getSource()){
			VehiclesManagementPage vmp = new VehiclesManagementPage();
			this.setVisible(false);
		}
	}
}