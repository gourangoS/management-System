package VehiclesEntityList;
import VehiclesEntity.Vehicle;

public class VehicleList{
	Vehicle vehicles[];
	public VehicleList(){
		vehicles = new Vehicle[10];
	}
	public VehicleList(int size){
		vehicles = new Vehicle[size];
	}
	public void insert(Vehicle v){
		boolean flag = false;
		for(int i=0;i<vehicles.length;i++){
			if(vehicles[i]==null){
				vehicles[i] = v;
				flag= true;
				break;
			}
		}
		if(flag){
			System.out.println(" THE VEHICLE DETAILS INSERTED");
			
		}
		else{
			System.out.println("THE VEHICLE DETAILS NOT INSERTED");
		}
		
	}
	public Vehicle getByVehicleRegistrationCode(String vehicleRegistrationCode){
		boolean flag = false;
		Vehicle v = null;
		for(int i=0;i<vehicles.length;i++){
			if(vehicles[i]!=null){
				if(vehicles[i].getVehicleRegistrationCode().equals(vehicleRegistrationCode)){
					v=vehicles[i];
					flag = true;
				}
			}
		}
		if(flag){
			System.out.println(" THE VEHICLE FOUND");
			System.out.println("THE DETAILS IS:");
			v.showDetails();
			v.getRent();
		}
		else{
			System.out.println("THE VEHICLE  NOT FOUNDED");
		}
		return v;
		
	}
	public void removeByVehicleRegistrationCode(String vehicleRegisCode){
		boolean flag = false;
		for(int i=0;i<vehicles.length;i++){
			if(vehicles[i]!=null){
				if(vehicles[i].getVehicleRegistrationCode().equals(vehicleRegisCode)){
					vehicles[i]=null;
					flag= true;
				}
			}
		}
		if(flag){
			System.out.println(" THE VEHICLE DETAILS DELETED");
			
		}
		else{
			System.out.println("THE VEHICLE DETAILS NOT FOUND");
		}
	}
		public void showAllVehicle(){
			for(int i=0;i<vehicles.length;i++){
				if(vehicles[i]!=null){
					vehicles[i].showDetails();
					vehicles[i].getRent();
				}
			}
		}
		public String getAllVehicleString(){
			String allVehicle=" ";
			for(int i=0;i<vehicles.length;i++){
				if(vehicles[i]!=null){
					allVehicle+=vehicles[i].getVehicleDetails();
				}
			}
			return allVehicle;
		}
	
	
}