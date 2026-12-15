package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class Person
{
	private String name;
	private int age;
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getAge() {
		return age;
	}	
	
	void displayDetails()
	{
		System.out.println("Name :"+ name);
		System.out.println("Age :"+age);
	}
	
}
public class ThisDemo1 {

	public static void main(String[] args) {
		Person p1=new Person();
		p1.setName("Tejas");
		p1.setAge(27);
		
		Person p2=new Person();
		p2.setName("Mamatha");
		p2.setAge(23);
		
		System.out.println("First Person Details");
		p1.displayDetails();
		
		System.out.println("Second Person Details");
		p2.displayDetails();
	
		

	}

}
