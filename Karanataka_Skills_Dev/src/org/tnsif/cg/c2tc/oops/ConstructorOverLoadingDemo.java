package org.tnsif.cg.c2tc.oops;

class Employee5
{
	int employeeId;
	String employeeName;
	String department;
	double salary;
	
	//Default constructor
	Employee5()
	{
		
	}
	//constructor with 2 parameters
	Employee5(int employeeId,String Name)
	{
		this.employeeId=employeeId;
		employeeName=Name;
				
	}
	//constructor with 3 parameters
	Employee5(int employeeId,String employeeName,String department)
	{
		this.employeeId=employeeId;
		this.employeeName=employeeName;
	    this.department=department;
				
	}
	//constructor with 4 parameters
	Employee5(int employeeId,String employeeName,String department,double salary)
	{
		this.employeeId=employeeId;
		this.employeeName=employeeName;
	    this.department=department;
	    this.salary=324500;
				
	}
	
	void displayDetails()
	{
		System.out.println("EmployeeID: "+employeeId);
		System.out.println("Employee Name: "+employeeName);
		System.out.println("Department: "+department);
		System.out.println("Salary: "+salary);
		System.out.println("--------");
	}
}
public class ConstructorOverLoadingDemo {

	public static void main(String[] args) {
		Employee5 emp1=new Employee5();//DF
		
		Employee5 emp2=new Employee5(102,"Hema");
		
		Employee5 emp3=new Employee5(101,"Lokesh","Sales");

		
		Employee5 emp4=new Employee5(103,"Sushma","HR");
		
		emp1.displayDetails();
		emp2.displayDetails();
		emp3.displayDetails();
		emp4.displayDetails();

	}

}
