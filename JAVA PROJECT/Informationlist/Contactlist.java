package Informationlist;
import Information.Contact;


public class Contactlist{
	Contact contacts[];
	public Contactlist(){
		contacts = new Contact[10];
		
	}
	public Contactlist(int size){
		contacts = new Contact[size];
	}
	public void insert(Contact c){
		boolean flag = false;
		for(int i =0;i<contacts.length;i++){
			if(contacts[i] == null){
				contacts[i] = c;
			    flag = true;
				break;
			}
		}
		if(flag){
			System.out.println("CONTACT HAVE BEEN INSERT");
		}
		else {
			System.out.println("FAILD TO INSERT ");
		}
	}
	public Contact getById(String id){
		boolean flag= false;
		Contact c = null;
		for(int i =0;i<contacts.length;i++){
			if(contacts[i]!=null){
				if(contacts[i].getPersonId().equals(id)){
					c = contacts[i];
					flag = true;
				}
			}
		}
		if(flag){
			System.out.println("CONTACT FOUNDED");
     		System.out.println("THE CONTACT IS:");
			c.showDetails();
			c.showOperator();
			
		}
		else {
			System.out.println("NO CONTACT FOUND ON THIS ID");
		}
		return c;
	}
	public void removeById(String id){
		boolean flag= false;
		for(int i =0;i<contacts.length;i++){
			if(contacts[i]!=null){
				if(contacts[i].getPersonId().equals(id)){
					contacts[i]=null;
					flag=true;
				}
			}
		}
		if(flag){
			System.out.println("Contact Removed");
		}
		else {
			System.out.println("CONTACT NOT REMOVE BY ID");
			
		}
	}
	public void showAll(){
		for(int i =0;i<contacts.length;i++){
		if(contacts[i]!=null){
			contacts[i].showDetails();
			contacts[i].showOperator();
		 }
	   }
	  
	
    }
	public String getAllString(){
		String allContact =" ";
		for(int i=0;i<contacts.length;i++){
			if(contacts[i]!=null){
				allContact += contacts[i].getContactAsString();
			}
			
		}
		return allContact;
	}
}