package day4assignment;



public class bike implements Rentable{
     String brand;
     int dailyRent;
     bike(String brand){
    	 this.brand=brand;
    	 this.dailyRent=400;
     }
	@Override
	public int calcualteRent(int days) {
		// TODO Auto-generated method stub
		return dailyRent*days;
	}

	@Override
	public void displayDetails() {
		// TODO Auto-generated method stub
		System.out.println("bike brand is "+brand);
	}

}
