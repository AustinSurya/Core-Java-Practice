package com.fileIo;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;

class Student implements Serializable {
	
	private static final long serialuid = 1l;
	
	String Name = "Sandeep";
	transient String password = "Sndp123" ;
}

public class SerlizationTest {

	public static void main(String[] args) throws IOException {
		
		Student s = new Student();
		
		File f = new File("C:\\java26\\FileIO\\test.ser");
		FileOutputStream fis = new FileOutputStream(f);
		
		try(ObjectOutputStream oos = new ObjectOutputStream(fis)){
			oos.writeObject(oos);
		}

	}

}


