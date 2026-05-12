package day4assignment;

public class Manager extends Employee{
	Manager(String name,double salary){
		super(name,salary);
	}
	public double calculateBonus() {
		return (salary/100)*10;
	}
}
