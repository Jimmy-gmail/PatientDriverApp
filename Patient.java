package default_package;
/* 

 * Class: CMSC203  

 * Instructor: Gary Thai

 * DescriptionThe class where all of the Patients personal information is placed and turned into an object
 * Due: 10/3/2025 

 * Platform/compiler: Eclipse 

 * I pledge that I have completed the programming  

 * assignment independently. I have not copied the code  

 * from a student or any source. I have not given my code  

 * to any student. 

   Print your Name here: Ratan Hatte 

*/ 
public class Patient {
	private String fName;
	private String lName;
	private String mName;
	private String address;
	private String city;
	private String state;
	private String zipCode;
	private String phoneNumber;
	private String eName;
	private String ePhoneNumber;
	
	public Patient() {
		
	}
	public Patient(String f, String m, String l) {
		 fName = f;
		 mName = m;
		 lName = l;
		 
	}
	public Patient(String first, String m, String l,String a,String b, String c, String d, String e, String f, String g) {
		fName = first;
		 mName = m;
		 lName = l;
		 address = a;
		 city = b;
		 state = c;
		 zipCode = d;
		 phoneNumber = e;
		 eName = f;
		 ePhoneNumber = g;
		 
	}
	public String getFirstName() {
		return fName;
	}
	public String getLastName() {
		return lName;
	}
	public String getMiddleName() {
		return mName;
	}
	public String getAddress() {
		return address;
	}
	public String getCity() {
		return city;
	}
	public String getState() {
		return state;
	}
	public String getZipCode() {
		return zipCode;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public String getEmergencyName() {
		return eName;
	}
	public String getEmergencyPhone() {
		return ePhoneNumber;
	}
	
	public void setFirstName(String f) {
		fName = f;
	}
	public void setMiddleName(String f) {
		mName = f;
	}
	public void setLastName(String f) {
		lName = f;
	}
	public void setAddress(String f) {
		address = f;
	}
	public void setCity(String f) {
		city = f;
	}
	public void setState(String f) {
		state = f;
	}
	public void setZipCode(String f) {
		zipCode = f;
	}
	public void setEmergencyName(String f) {
		eName = f;
	}
	public void setEmergencyPhone(String f) {
		ePhoneNumber = f;
	}
	
	public String buildFullName(){
		return (fName + " " + mName + " " + lName);
	}
	public String buildAddress() {
		return (address + " " + city +" " + state + " " + zipCode);
	}
	public String buildEmergencyContact() {
		return (eName + " " + ePhoneNumber);
	}
	public String toString() {
		return (this.buildFullName() + "\n" + this.buildAddress() + "\n" + this.buildEmergencyContact());
	}
	

}
