package default_package;

/* 

 * Class: CMSC203  

 * Instructor: Gary Thai

 * Description: The class where the user gets their procedure data stored and turned into an object
 * Due: 10/3/2025 

 * Platform/compiler: Eclipse 

 * I pledge that I have completed the programming  

 * assignment independently. I have not copied the code  

 * from a student or any source. I have not given my code  

 * to any student. 

   Print your Name here: Ratan Hatte 

*/ 
public class Procedure {
String procedureName;
String date;
String practicionerName;
double charges;

public Procedure() {
	
}
public Procedure(String p, String d) {
	procedureName = p;
	date = d;
	
}
public Procedure(String p, String d, String pr, double ch) {
	procedureName = p;
			this.date = d;
	this.practicionerName =  pr;
	this.charges = ch;
}	
public String getProcedureName() {
	return this.procedureName;
}
public String getPracticionerName() {
	return this.practicionerName;
}
public String getDate() {
	return this.date;
}
public double getCharges() {
	return charges;
}
public void setCharges(double c) {
	c = Math.round(c*100);
	c/=100.0;
	this.charges = c;
}
public void setDate(String d) {
	this.date = d;
}
public void setProcedureName(String p) {
	this.procedureName = p;
}
public void setPracticionerName(String p) {
	this.practicionerName = p;
}
public String toString() {
	return ("Procedure: " + this.procedureName + "\n" + "Procedure Date: " + date + "\n" + "Practicioner: "+ this.practicionerName + "\n" + "Charge = " + charges );
}
}
