package day4assignment;

import java.util.Scanner;

public class RentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your choice bike or car");
		String s=sc.nextLine();
		System.out.println("enter days");
		int n=sc.nextInt();
		switch (s) {
		case "car":
			car c1=new car("hondacity");
			   c1.displayDetails();
			   System.out.println(c1.calcualteRent(n));
		case "bike":
			   bike b1=new bike("royal");
			   b1.displayDetails();
			   System.out.println(b1.calcualteRent(n));

		}
//   car c1=new car("hondacity");
//   c1.displayDetails();
//   System.out.println(c1.calcualteRent(n));
//   bike b1=new bike("royal");
//   b1.displayDetails();
//   System.out.println(b1.calcualteRent(n));
	}
}
