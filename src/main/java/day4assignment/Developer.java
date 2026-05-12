package day4assignment;

class Developer extends Employee{
	Developer(String name,double salary){
		super(name,salary);
	}
	public double calculateBonus() {
		return ((salary/100)*7);
	}
}
