package com.fileIo;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class TestFileIo {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		
		PrintWriter pw = new PrintWriter("C:\\java26\\test.txt");
		
		pw.println("testing file io");
		pw.flush();
		
		System.out.println("hello");
	}

}
