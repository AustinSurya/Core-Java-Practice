package com.langfundatmentals;

public class Bike {
	
	String bike ;
	int mileage;
	double price;
	
	 Bike() {
		System.out.println("no agrs const");	
		this("unknow");
	}
	 
	Bike(String bike) {
		System.out.println("1 agrs const called");
		this(bike,20);
	}
	
	Bike(String bike, int mileage ){
		System.out.println("2 args const called");
		this(bike,mileage,50000);
	}
	
	Bike(String bike, int mileage, double price ){
		System.out.println("3 args const called");
		this.bike = bike;
		this.mileage = mileage;
		this.price = price;
		
	}
	
	public static void main(String agrs[]) {
		Bike fz = new Bike("activa", 55, 60000.0);
		fz.bikeinfo();
	}
	void bikeinfo() {
		
		System.out.println("bike : "+ bike);
		System.out.println("mileage : "+mileage);
		System.out.println("price : "+price);
	}

}
