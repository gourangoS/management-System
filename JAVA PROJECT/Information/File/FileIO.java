package File;
import Information.Contact;
import Informationlist.*;
import java.io.*;
import java.util.Scanner;


public class FileIO{
	public static boolean checkUser(String userName, String passward){
		boolean flag = false;
		
		try{
			File file = new File("./File/Data/LoginInfo.txt");
			Scanner filesc = new Scanner(file);
			while(filesc.hasNextLine()){
				String line = filesc.nextLine();
				String data[] = line.split(";");
			if(userName.equals(data[0]) && passward.equals(data[1])){
				flag = true;
				break;
			}
			
				
			}
			filesc.close();
		}
		catch(Exception e){
			System.out.println("FILE CAN NOT READ");
		}
		return flag;
	}
	public static void addUser(String userName , String passward){
		try{
			FileWriter writer = new FileWriter(new File("./File/Data/LoginInfo.txt"),true);
			writer.write(userName+";"+passward+"\n");
			writer.flush();
			writer.close();
		}
		catch(Exception e){
			System.out.println("CANT NOT WRITE ");
		}
	}
	
	public static void loadContact(Contactlist contacts){
		try{
			File file =new File("./File/Data/Information.txt");
			Scanner filesc = new Scanner(file);
			while(filesc.hasNextLine()){
				String line = filesc.nextLine();
				String data[] = line.split(";");
				Contact c = new Contact(data[0],data[1],data[2],Integer.parseInt(data[3]),data[4]);
				contacts.insert(c);	
			}
			filesc.close();
		}
		catch(Exception e){
			e.printStackTrace();
			System.out.println("FILE CAN NOT READ");
			
		}
	}
	
	
	public static void saveContact(Contact c){
		try{
			FileWriter writer = new FileWriter(new File("./File/Data/Information.txt"),true);
			String line = c.getPersonId()+";"+c.getPersonName()+";"+
			              c.getGender()+";"+c.getAge()+";"+
						  c.getMobileNumber()+"\n";
			writer.write(line);
            writer.flush();
            writer.close();			
						  
		}
		catch(Exception e ){
			System.out.println("CAN NOT READ FILE");
		}
	}
	
	
}