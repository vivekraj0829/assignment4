package day4assignment;

import java.util.Scanner;

public class EmpMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter manager name salary");
		String name=sc.next();
		System.out.println("enter salary ");
		double salary=sc.nextDouble();
		System.out.println("enter developer name salary ");
		String name1=sc.next();
		System.out.println("enter salary");
		double salary1=sc.nextDouble();
		 Manager s=new Manager(name,salary);
		  s.display();
	      System.out.println("bonus is"+s.calculateBonus());
	      Developer d1=new Developer(name1,salary1);
	      d1.display();
	      System.out.println("bonus is"+d1.calculateBonus());
	}

}
