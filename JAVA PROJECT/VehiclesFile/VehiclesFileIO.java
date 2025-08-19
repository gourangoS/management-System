package VehiclesFile;
import VehiclesEntity.Vehicle;
import VehiclesEntityList.*;
import java.io.*;
import java.util.Scanner;

public class VehiclesFileIO{
	public static void saveVehiclesInfo(Vehicle v){
		try{
			FileWriter writer = new FileWriter(new File("./VehiclesFile/VehicleDetails/VehiclesInfo.txt"),true);
			String line = v.getVehicleType()+";"+v.getVehicleBand()+";"+
			              v.getVehicleRegistrationCode()+";"+v.getVehicleRent()+";"+
						  v.getRentTimeLimit()+";"+v.getNumberOfVehicle()+";"+
						  v.getNationalId()+"\n";
			
			writer.write(line);
			writer.flush();
			writer.close();
		}
		catch(Exception e){
			System.out.println("CAN NOT WRITE FILE");
		}
	}
	public static void readVehicleInfo(VehicleList vehicleslist){
		try{
			
		   File file = new File("./VehiclesFile/VehicleDetails/VehiclesInfo.txt");

		   Scanner fileSc = new Scanner(file);
		   while(fileSc.hasNextLine()){
			   String line= fileSc.nextLine();
			   String data[] = line.split(";");
			   Vehicle v = new Vehicle(data[0],data[1],data[2],Double.parseDouble(data[3]),Double.parseDouble(data[4]),Integer.parseInt(data[5]),data[6]);
			   vehicleslist.insert(v);
			   
		   }
		   fileSc.close();
		}
		catch(Exception e ){
			e.printStackTrace();
			System.out.println("FILE CAN NOT READ");
			
		}
	}
}