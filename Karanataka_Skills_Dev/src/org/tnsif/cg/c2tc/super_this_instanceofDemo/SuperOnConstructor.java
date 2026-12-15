package org.tnsif.cg.c2tc.super_this_instanceofDemo;
class Patient2 //parent class
{
	String patientId;
	String name;
	
	Patient2(String patientID,String name)
	{
		this.patientId=patientID;
		this.name=name;
		System.out.println("Parent constructor :"+name);
		
	}
}
class InsuredPatient2 extends Patient2 //child class
{
	String insuranceCompany;
	
	InsuredPatient2(String patientId,String name,String insuranceCompany)
	{
		super(patientId,name);
		this.insuranceCompany=insuranceCompany;
		System.out.println("Child constructor :Insurance linked to"+insuranceCompany);
	}
	void showDetails()
	{
		System.out.println("PatientID :"+patientId);
		System.out.println("Name :"+name);
		System.out.println("Insurance :"+insuranceCompany);
	}
	
}
public class SuperOnConstructor {

	public static void main(String[] args) {
		InsuredPatient2 insuredpatient=new InsuredPatient2("P201","Suresh","Star Health");
		insuredpatient.showDetails();

	}

}
