package com.oops;

class Book{
	
	
	static Paper obj = new Paper();
}	
	
class Paper{
	
	void show(){
		System.out.println("hello");
	}
}

public class ExperimentOnSystemClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Book.obj.show();

	}

}
