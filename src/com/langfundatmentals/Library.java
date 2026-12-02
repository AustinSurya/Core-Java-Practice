package com.langfundatmentals;

public class Library {

	int bookid;
	String bookTitle;
	String authorname;
	int availableCopies;
	
	static String libraryName;
	static String librarianName;
	
	void displayBookDetails(){
		
		System.out.println("BookID : "+ bookid);
		System.out.println("BookTitle :"+ bookTitle);
		System.out.println("authorname : "+ authorname);
		System.out.println("availableCopies : "+ availableCopies);
		
	}
	
	
	void issueBook() {
		
		availableCopies--;
		System.out.println("Updated available Copies are : "+ availableCopies);

		
	}

	static void displayLibraryDetails() {
		
		System.out.println("libraryName :"+libraryName);
		System.out.println("librarianName :"+ librarianName);
		
	}
	static void changeLibrarian() {
		
		librarianName ="ghj";
		System.out.println(librarianName);
		
	}
	
	public static void main(String args[]) {
		
		Library book1 = new Library();
		
		book1.bookid = 1;
		book1.authorname = "james";
		book1.bookTitle = "java";
		book1.availableCopies = 10;
		
		librarianName = "jon";
		libraryName = "WhiteHouse";
		
		book1.displayBookDetails();
		displayLibraryDetails();
		book1.issueBook();
		changeLibrarian();
	}
	
}
