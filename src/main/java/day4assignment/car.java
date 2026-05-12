package day4assignment;


public class car implements Rentable{

	String brand;
	int dailyRent;
	car(String brand){
		this.brand=brand;
		this.dailyRent=1000;
	}
	
	@Override
	public int calcualteRent(int days) {
		// TODO Auto-generated method stub
		return dailyRent*days;
	}

	@Override
	public void displayDetails() {
		// TODO Auto-generated method stub
		System.out.println("car brand :"+brand);
	}

}
