package day4assignment;

import java.util.Scanner;

public class Account1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter savings amount ");
		   int n=sc.nextInt();
           SavingsAccount ac=new SavingsAccount(101,0);
           ac.deposit(n);
           System.out.println(ac.calculateIntrest());
           System.out.println("enter current  amount ");
           int n1=sc.nextInt();
           CurrentAccount ac1=new CurrentAccount(201,1000);
           ac1.deposit(n1);
           System.out.println(ac1.calculateIntrest());
           
	}

}
