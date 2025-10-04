package default_package;

import java.util.Scanner;

public class PatientDriverApp {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		String fName;
		 String lName;
		 String mName;
		 String address;
		 String city;
		 String state;
		 String zipCode;
		 String phoneNumber;
		 String eName;
		 String ePhoneNumber;
		 String procedureName;
		 String date;
		 String practicionerName;
		 double charges;
		 System.out.println("Enter your first name");
		 fName = input.nextLine();
		 System.out.println("Enter your middle name");
		 mName = input.nextLine();
		 System.out.println("Enter your last name");
		 lName = input.nextLine();
		 System.out.println("Enter your address");
		 address = input.nextLine();
		 System.out.println("Enter your city");
		 city = input.nextLine();
		 System.out.println("Enter your state");
		 state = input.nextLine();
		 System.out.println("Enter your zip code");
		 zipCode = input.nextLine();
		 System.out.println("Enter your phone number");
		 phoneNumber = input.nextLine();
		 System.out.println("Enter your Emergency Contract's name");
		 eName = input.nextLine();
		 System.out.println("Enter your Emergency Contact's phone number");
		 ePhoneNumber = input.nextLine();
		 Patient customer = new Patient(fName,mName,lName,address,city,state,zipCode, phoneNumber,eName,ePhoneNumber);
		 
		 System.out.println("Please enter the procedure's name");
		 procedureName = input.nextLine();
		 System.out.println("Please enter the procedure's date");
		 date = input.nextLine();
		 Procedure pro1 = new Procedure(procedureName,date);
		 System.out.println("Please enter Practicioner name");
		 practicionerName = input.nextLine();
		 pro1.setPracticionerName(practicionerName);
		 System.out.println("Please enter the fee");
		 double fee = input.nextDouble();
		 
		 
		 pro1.setCharges(fee);
		 
		 Procedure pro2 = new Procedure();
		 System.out.println("Please enter the procedure's name");
		 input.nextLine();
		 procedureName = input.nextLine();
		 pro2.setProcedureName(procedureName);
		 System.out.println("Please enter the procedure's date");
		 date = input.nextLine();
		 pro2.setDate(date);
		 System.out.println("Please enter Practicioner name");
		 practicionerName = input.nextLine();
		 pro2.setPracticionerName(practicionerName);
		 System.out.println("Please enter the fee");
		 charges = input.nextDouble();
		 pro2.setCharges(charges);
		 
		 System.out.println("Please enter the procedure's name");
		 input.nextLine();
		 procedureName = input.nextLine();
		 System.out.println("Please enter the procedure's date");
		 date = input.nextLine();
		
		 System.out.println("Please enter Practicioner name");
		 practicionerName = input.nextLine();
		 
		 System.out.println("Please enter the fee");
		 charges = input.nextDouble();
		 
		 Procedure pro3 = new Procedure(procedureName,date,practicionerName,charges);
		 displayPatient(customer);
		 System.out.println("");
		 displayProcedure(pro1);
		 System.out.println("");
		 displayProcedure(pro2);
		 System.out.println("");
		 displayProcedure(pro3);
		 System.out.println("");
		 calculateTotalCharges(pro1,pro2,pro3);
	}
	public static void displayPatient(Patient p) {
		System.out.println("Name: "+  p.buildFullName());
		System.out.println("Address"  + p.buildAddress());
		System.out.println("Emergency Contact " + p.buildEmergencyContact());
	}
	public static void displayProcedure(Procedure p) {
		System.out.println("Procedure" + p.getProcedureName());
		System.out.println("Procedure Date " + p.getDate());
		System.out.println("Practioner name " + p.getPracticionerName());
		System.out.println("Charge = " + p.getCharges());
	}
	public static void calculateTotalCharges(Procedure one, Procedure two, Procedure three) {
		System.out.println("Total charges: " + (one.getCharges() + two.getCharges() + three.getCharges()));
	}
}
