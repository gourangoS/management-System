package VehiclesEntity;

public class Vehicle{
	private String vehicleType;
	private String vehicleBand;
	private String vehicleRegistrationCode;
	private String nationalId;
	private double vehicleRent;
	private double rentTimeLimit;
	private  int numberOfVehicle;
	
	
	
	public Vehicle(){
	}
	
	public Vehicle(String vehicleType,String vehicleBand, String vehicleRegistrationCode,double vehicleRent,double rentTimeLimit,int numberOfVehicle,String nationalId){
		this.vehicleType = vehicleType;
		this.vehicleBand = vehicleBand;
		this.vehicleRegistrationCode = vehicleRegistrationCode;
		this.vehicleRent= vehicleRent;
		this.rentTimeLimit= rentTimeLimit;
		this.numberOfVehicle=numberOfVehicle;
		this.nationalId = nationalId;
		
		
	}
	public void setVehicleType(String vehicleType){
		this.vehicleType = vehicleType;
	}
	public String getVehicleType(){
		return vehicleType;
	}	
	public void setVehicleBand(String vehicleBand){
		this.vehicleBand = vehicleBand;
	}
	public String getVehicleBand(){
		return vehicleBand;
	}
	public void setVehicleRegistrationCode(String vehicleRegistrationCode){
		this.vehicleRegistrationCode = vehicleRegistrationCode;
	}
	public String getVehicleRegistrationCode(){
		return vehicleRegistrationCode;
	}
	public void setNationalId(String nationalId){
		this.nationalId = nationalId;
	}
	public String getNationalId(){
		return nationalId;
	}
	public void setVehicleRent(double vehicleRent){
		if(vehicleRent>=0){
		     this.vehicleRent = vehicleRent;
		}
	}
	public double getVehicleRent(){
		return vehicleRent;
	}
	public void setRentTimeLimit(double rentTimeLimit){
		if(rentTimeLimit>0){
			this.rentTimeLimit = rentTimeLimit;
		}
	}
	public double getRentTimeLimit(){
		return rentTimeLimit;
	}
	public void setNumberOfVehicle(int numberOfVehicle){
		if(numberOfVehicle>0){
		    this.numberOfVehicle = numberOfVehicle;
		}
	}
	public int getNumberOfVehicle(){
		return numberOfVehicle;
	}
	
	
	public void totalNumberOfVehicle(int x ){
		if(numberOfVehicle>=0){
		     numberOfVehicle +=x;
		}
	}
	public void showDetails(){
		System.out.println("--------------------");
		System.out.println("VECHEL TYPE : "+vehicleType);
		System.out.println("BAND OF VECHEL : "+vehicleBand);
		System.out.println("REGISTRATION CODE OF VECHELS : "+vehicleRegistrationCode);
		System.out.println("VICHELS RENT PER DAY/PER HOURS: "+vehicleRent);
		System.out.println("FOR HOW MANY DAYS IS THE RENTAL REQUIRED : "+rentTimeLimit);
		System.out.println("HOW MANY VECHEL HAVE : " +numberOfVehicle);
		
	
	}
	
	public String getVehicleDetails(){
		return "-------------------------"+"\n"+
		       "VECHEL TYPE : "+vehicleType+"\n"+
			   "BAND OF VECHEL : "+vehicleBand+"\n"+
			   "REGISTRATION CODE OF VECHELS : "+vehicleRegistrationCode+"\n"+
			   "VECHELS RENT PER DAY/PER HOURS: "+vehicleRent+"\n"+
			   "FOR HOW MANY DAYS IS THE RENTAL REQUIRED : "+rentTimeLimit+"\n"+
			   "HOW MANY VECHEL HAVE : " +numberOfVehicle+"\n"+getRent()+"\n"+
			   "PERSON NATIONAL ID (WHO GET RENT):"+nationalId+"\n";
			   
			   
			 
		
	}
	public void TotalRent(){

		System.out.println("TOTAL RENT :"+vehicleRent*rentTimeLimit);
	   
	 }
	 public String getRent(){
		return  "TOTAL RENT:"+(vehicleRent*rentTimeLimit);


	 }
	
	
	
	
}