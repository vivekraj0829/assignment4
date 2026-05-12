package day4assignment;

public class Employee {
	String name;
    double salary;
	public Employee(String name,double salary){
		this.name=name;
		this.salary=salary;
		
	}
	public double calculateBonus() {
		return (salary/100)*5;
	}
void display() {
	System.out.println("name is "+name);
	System.out.println("bonus is "+salary);
}
}
