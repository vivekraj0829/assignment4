package day4assignment;

public abstract class  Account {
    int accountNumber;
    double balance;
    
    Account(int accountNumber,double balance){
    	this.accountNumber=accountNumber;
    	this.balance=balance;
    }
    void deposit(double amount) {
    	balance=balance+amount;
    	
    }
    
}
class SavingsAccount extends Account{

	SavingsAccount(int accountNumber, double balance) {
		super(accountNumber, balance);
		// TODO Auto-generated constructor stub
	}
	double  calculateIntrest() {
		return (balance/100)*4;
	}
	
}
class CurrentAccount extends Account{

	CurrentAccount(int accountNumber, double balance) {
		super(accountNumber, balance);
		// TODO Auto-generated constructor stub
	}
	double calculateIntrest() {
		return 0.0;
	}
}
