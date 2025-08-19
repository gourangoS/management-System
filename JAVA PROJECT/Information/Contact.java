package Information;
public class Contact
{
	private String personName;
    private String personId;
    private int age;
    private String mobileNumber;
    private String gender;  
	
	public Contact()
	{
		
	}
	public Contact(String personName,String personId,String gender,int age,String mobileNumber)
	{
		this.personName = personName;
        this.personId = personId;
        this.age = age;
        this.mobileNumber = mobileNumber;
        this.gender = gender;
	}
    public void setPersonName(String personName)
	{
		this.personName = personName;
	}
	public void setPersonId(String personId)
    {
		this.personId = personId;
	}
    public void setAge(int age)
    {
		this.age = age;
	}
    public void setMobileNumber(String mobileNumber)
	{
		this.mobileNumber=mobileNumber;
	}
	public void setGender(String gender)
	{
		this.gender = gender;
	}
	public String getPersonName()
	{
		return personName;
	}
	public String getPersonId()
	{
        return personId;
    }
	public int getAge()
	{
        return age;
    }
	public String getMobileNumber() 
	{
        return mobileNumber;
    }
	public String getGender()
	{
        return gender;
    }
	public void showDetails() 
	{
		System.out.println("--------------------------------");
        System.out.println("Name          : " + personName);
        System.out.println("ID            : " + personId);
        System.out.println("Age           : " + age);
		System.out.println("Gender        : " + gender);
        System.out.println("Mobile Number : " + mobileNumber);
        
    }
	public String getContactAsString(){
		return  "-------------------------"+"\n"+
			    "PERSON Id     : "+personId+"\n"+
				"PERSON Name   : "+personName+"\n"+
				"GENDER        : "+gender+"\n"+
				"AGE           :"+age+"\n"+
				"MOBILE NUMBER : "+mobileNumber+"\n"+
				"Operator : "+getOperator()+"\n"+
				"-------------------------"+"\n";
	}
	
	public void showOperator() 
	{
		if (mobileNumber.substring(0, 3).equals("017") || mobileNumber.substring(0, 3).equals("013")) 
	    {
			System.out.println("Operator  : **GRAMEN PHONE**");				
		}
		else if (mobileNumber.substring(0, 3).equals("018"))
		{
			System.out.println("Operator  : **ROBI**");
		}
		else if (mobileNumber.substring(0, 3).equals("016")) 
		{
			System.out.println("Operator  : **AIRTEL**");
		}
		else if (mobileNumber.substring(0, 3).equals("019") || mobileNumber.substring(0, 3).equals("014")) 
		{
			System.out.println("Operator  : **BAGNLALINK**");
		}
		else if (mobileNumber.substring(0, 3).equals("015")) 
		{
			System.out.println("Operator  : **TELITALK**");
		}
		else
		{
		    System.out.println("Operator  : Unknown");
		}
		System.out.println("--------------------------------");
	}	
	
	///RETURN OPERATOR
	public String getOperator() 
	{
		if (mobileNumber.substring(0, 3).equals("017") || mobileNumber.substring(0, 3).equals("013")) 
	    {
			return "GRAMEN PHONE";				
		}
		else if (mobileNumber.substring(0, 3).equals("018"))
		{
			return "ROBI";
		}
		else if (mobileNumber.substring(0, 3).equals("016")) 
		{
			return "AIRTEL";
		}
		else if (mobileNumber.substring(0, 3).equals("019") || mobileNumber.substring(0, 3).equals("014")) 
		{
			return "BAGNLALINK";
		}
		else if (mobileNumber.substring(0, 3).equals("015")) 
		{
			return "TELITALK";
		}
		else
		{
		    return "Unknown";
		}
	}	

}